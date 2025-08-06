package ib.app.championship.domain.service.impl;

import ib.app.championship.domain.exception.CampeonatoException;
import ib.app.championship.domain.exception.ObjetoNaoEncontradoException;
import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.Classificacao;
import ib.app.championship.domain.model.JogadorEntity;
import ib.app.championship.domain.model.PartidaEntity;
import ib.app.championship.domain.model.enums.EstagioEnum;
import ib.app.championship.domain.repository.CampeonatoRepository;
import ib.app.championship.domain.service.CampeonatoService;
import ib.app.championship.domain.service.JogadorService;
import ib.app.championship.domain.service.PartidaService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CampeonatoServiceImpl implements CampeonatoService {
    private final CampeonatoRepository campeonatoRepository;
    private final JogadorService jogadorService;
    private final PartidaService partidaService;


    @Override
    @Transactional
    public CampeonatoEntity save(CampeonatoEntity campeonatoEntity) {
        return this.campeonatoRepository.save(campeonatoEntity);
    }

    @Override
    public Optional<CampeonatoEntity> findById(Long id) {
        return this.campeonatoRepository.findById(id);
    }

    @Override
    public List<CampeonatoEntity> findAll() {
        return this.campeonatoRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        this.campeonatoRepository.deleteById(id);
    }

    @Override
    @Transactional
    public CampeonatoEntity criarCampeonato(CampeonatoEntity novoCampeonato) {
        CampeonatoEntity campeonato = new CampeonatoEntity(novoCampeonato.getDescricao(), novoCampeonato.getObservacoes());
        campeonato = this.save(campeonato);

        for (JogadorEntity jogador : novoCampeonato.getJogadores()) {
            JogadorEntity jogadorSalvo = this.jogadorService.save(new JogadorEntity(jogador.getNome(), jogador.getObservacoes(), campeonato));
            campeonato.getJogadores().add(jogadorSalvo);
        }

        campeonato.setPartidas(this.partidaService.criarPartidasPontosCorridos(campeonato));
        return this.save(campeonato);
    }

    @Override
    @Transactional
    public CampeonatoEntity mataMata(Long id) {
        CampeonatoEntity campeonato = this.findById(id).orElseThrow(() -> new ObjetoNaoEncontradoException("Campeonato não encontrado"));
        campeonato.setPartidas(this.partidaService.loadPartidasByCampeonato(campeonato));
        campeonato.setJogadores(this.jogadorService.loadJogadoresByCampeonato(campeonato));

        if (!campeonato.finalizouPontosCorridos()) {
            throw new CampeonatoException("Ainda existem partidas nos Pontos Corridos");
        }

        if (campeonato.getFaseCampeonato() == EstagioEnum.PONTOS_CORRIDOS) {
            return this.criarPrimeiraFaseMataMata(campeonato);
        } else if (campeonato.getFaseCampeonato() == EstagioEnum.OITAVAS) {
            return this.criarMataMata(campeonato, EstagioEnum.OITAVAS, EstagioEnum.QUARTAS);
        } else if (campeonato.getFaseCampeonato() == EstagioEnum.QUARTAS) {
            return this.criarMataMata(campeonato, EstagioEnum.QUARTAS, EstagioEnum.SEMIFINAL);
        } else if (campeonato.getFaseCampeonato() == EstagioEnum.SEMIFINAL) {
            return this.criarMataMata(campeonato, EstagioEnum.SEMIFINAL, EstagioEnum.FINAL);
        }

        return campeonato;
    }

    private CampeonatoEntity criarPrimeiraFaseMataMata(CampeonatoEntity campeonato) {
        List<Classificacao> classificacoes = this.gerarClassificacao(campeonato.getId());

        int numJogadores    = classificacoes.size();
        int faseInicial = 0;
        EstagioEnum estagio = null;

        if (numJogadores >= 32) {
            faseInicial = 8;
            estagio = EstagioEnum.OITAVAS;
        } else {
            faseInicial = 4;
            estagio = EstagioEnum.QUARTAS;
        }

        if (numJogadores < 8) {
            throw new CampeonatoException("Número de jogadores insuficientes");
        }

        classificacoes = classificacoes.subList(0, faseInicial * 2);

        List<JogadorEntity> jogadores = classificacoes.stream().map(Classificacao::getJogador).toList();
        List<PartidaEntity> mataMata = this.partidaService.criarConfrontosMataMata(campeonato, jogadores, estagio);
        campeonato.getPartidas().addAll(mataMata);

        return this.save(campeonato);
    }

    private CampeonatoEntity criarMataMata(CampeonatoEntity campeonato, EstagioEnum faseAtual, EstagioEnum faseSeguinte) {
        List<JogadorEntity> vencedores = campeonato.getPartidas().stream()
                .filter(p -> p.getEstagio() == faseAtual)
                .map(PartidaEntity::getVencedor)
                .toList();

        List<PartidaEntity> mataMata = this.partidaService.criarConfrontosMataMata(campeonato, vencedores, faseSeguinte);
        campeonato.getPartidas().addAll(mataMata);

        return this.save(campeonato);
    }

    @Override
    public List<Classificacao> gerarClassificacao(Long id) {
        CampeonatoEntity campeonato = this.findById(id).orElseThrow(() -> new ObjetoNaoEncontradoException("Campeonato não encontrado"));
        campeonato.setPartidas(this.partidaService.loadPartidasByCampeonato(campeonato));
        campeonato.setJogadores(this.jogadorService.loadJogadoresByCampeonato(campeonato));

        List<Classificacao> classificacoes = new ArrayList<>();

        for (JogadorEntity jogador : campeonato.getJogadores()) {
            Classificacao classificacao = new Classificacao(jogador);
            List<PartidaEntity> partidas = campeonato.getPartidasByJogador(jogador);
            partidas.stream()
                    .filter(p -> Objects.nonNull(p.getFinalizada()) && p.getFinalizada())
                    .forEach(partida -> {
                        if (partida.getVencedor() != null) {
                            if (partida.getVencedor().equals(jogador)) {
                                classificacao.adicionarVitoria();
                            } else {
                                classificacao.adicionarDerrota();
                            }
                        } else {
                            classificacao.adicionarEmpate();
                        }
                        if (partida.getJogador1().equals(jogador)) {
                            classificacao.adicionarPontosPro(partida.getPontosJogador1());
                            classificacao.adicionarPontosContra(partida.getPontosJogador2());
                        } else {
                            classificacao.adicionarPontosPro(partida.getPontosJogador2());
                            classificacao.adicionarPontosContra(partida.getPontosJogador1());
                        }
                    });

            classificacoes.add(classificacao);
        }

        classificacoes.sort((c1, c2) -> {
            int comparacao = c2.getPontos().compareTo(c1.getPontos());
            if (comparacao == 0) {
                comparacao = c2.getVitorias().compareTo(c1.getVitorias());
            }
            if (comparacao == 0) {
                comparacao = c2.getSaldoPontos().compareTo(c1.getSaldoPontos());
            }
            if (comparacao == 0) {
                comparacao = c2.getPontosPro().compareTo(c1.getPontosPro());
            }
            return comparacao;
        });

        return classificacoes;
    }
}
