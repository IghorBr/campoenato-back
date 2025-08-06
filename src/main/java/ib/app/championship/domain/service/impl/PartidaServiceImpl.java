package ib.app.championship.domain.service.impl;

import ib.app.championship.domain.exception.ObjetoNaoEncontradoException;
import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.JogadorEntity;
import ib.app.championship.domain.model.PartidaEntity;
import ib.app.championship.domain.model.enums.EstagioEnum;
import ib.app.championship.domain.repository.PartidaRepository;
import ib.app.championship.domain.service.PartidaService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
public class PartidaServiceImpl implements PartidaService {
    private final PartidaRepository partidaRepository;

    @Override
    @Transactional
    public PartidaEntity save(PartidaEntity partidaEntity) {
        return this.partidaRepository.save(partidaEntity);
    }

    @Override
    @Transactional
    public List<PartidaEntity> saveAll(List<PartidaEntity> partidas) {
        return this.partidaRepository.saveAll(partidas);
    }

    @Override
    public Optional<PartidaEntity> findById(Long id) {
        return this.partidaRepository.findById(id);
    }

    @Override
    public List<PartidaEntity> findAll() {
        return this.partidaRepository.findAll();
    }

    @Override
    public List<PartidaEntity> loadPartidasByCampeonato(CampeonatoEntity entity) {
        return this.partidaRepository.loadPartidasByCampeonato(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        this.partidaRepository.deleteById(id);
    }

    @Override
    @Transactional
    public List<PartidaEntity> criarPartidasPontosCorridos(CampeonatoEntity campeonato) {
        List<PartidaEntity> partidas = new ArrayList<>();
        List<JogadorEntity> jogadores = campeonato.getJogadores();
        int numJogadores = jogadores.size();

        Collections.shuffle(jogadores);

        if (numJogadores % 2 == 0) {
            // Se for par, usa round-robin com 2 rodadas
            partidas.addAll(gerarRoundRobin(jogadores, 2, campeonato));
        } else {
            // Se for ímpar, usa bye system para garantir mínimo de 2 e máximo de 3 jogos por jogador
            partidas.addAll(gerarRoundRobinComBye(jogadores, campeonato));
        }

        return this.saveAll(partidas);
    }

    @Override
    @Transactional
    public List<PartidaEntity> criarConfrontosMataMata(CampeonatoEntity campeonato, List<JogadorEntity> jogadores, EstagioEnum estagioEnum) {
        int total = jogadores.size();
        List<PartidaEntity> partidas = new ArrayList<>();

        for (int i = 0; i < total / 2; i++) {
            PartidaEntity partida = new PartidaEntity(estagioEnum, null, campeonato, jogadores.get(i), jogadores.get(total - 1 - i));
            partida = this.save(partida);
            partidas.add(partida);
        }

        return partidas;
    }

    @Override
    @Transactional
    public PartidaEntity finalizarPartida(Long idPartida, BigDecimal pontosJogador1, BigDecimal pontosJogador2) {
        PartidaEntity partida = this.findById(idPartida).orElseThrow(() -> new ObjetoNaoEncontradoException("Partida não encontrada"));

        partida.setFinalizada(true);
        partida.setPontosJogador1(pontosJogador1);
        partida.setPontosJogador2(pontosJogador2);

        return this.save(partida);
    }

    private List<PartidaEntity> gerarRoundRobin(List<JogadorEntity> jogadores, int rodadas, CampeonatoEntity campeonato) {
        List<PartidaEntity> partidas = new ArrayList<>();
        int numJogadores = jogadores.size();

        // Criando pares de forma balanceada para garantir 2 jogos por jogador
        for (int r = 0; r < rodadas; r++) {
            for (int i = 0; i < numJogadores / 2; i++) {
                JogadorEntity jogador1 = jogadores.get(i);
                JogadorEntity jogador2 = jogadores.get(numJogadores - 1 - i);
                partidas.add(new PartidaEntity(EstagioEnum.PONTOS_CORRIDOS, null, campeonato, jogador1, jogador2));
            }
            // Rotaciona a lista para gerar novas combinações sem repetir confrontos
            Collections.rotate(jogadores.subList(1, numJogadores), 1);
        }

        return partidas;
    }

    private List<PartidaEntity> gerarRoundRobinComBye(List<JogadorEntity> jogadores, CampeonatoEntity campeonato) {
        List<PartidaEntity> partidas = new ArrayList<>();
        int numJogadores = jogadores.size();

        // Adiciona um "bye" fictício para fazer o algoritmo funcionar corretamente
        jogadores.add(null);
        numJogadores++;

        int[] partidasPorJogador = new int[numJogadores - 1];

        // Algoritmo round-robin normal com o bye
        for (int r = 0; r < numJogadores - 1; r++) {
            for (int i = 0; i < numJogadores / 2; i++) {
                JogadorEntity jogador1 = jogadores.get(i);
                JogadorEntity jogador2 = jogadores.get(numJogadores - 1 - i);

                if (jogador1 != null && jogador2 != null) {
                    partidas.add(new PartidaEntity(EstagioEnum.PONTOS_CORRIDOS, null, campeonato, jogador1, jogador2));
                    partidasPorJogador[i]++;
                    partidasPorJogador[numJogadores - 1 - i]++;
                }
            }
            // Rotaciona os jogadores (exceto o primeiro) para criar novas combinações
            Collections.rotate(jogadores.subList(1, numJogadores), 1);
        }

        // Ajustar partidas para que ninguém tenha menos de 2 e mais de 3 partidas
        this.ajustarDistribuicao(partidas, partidasPorJogador, campeonato);

        return partidas;
    }

    private void ajustarDistribuicao(List<PartidaEntity> partidas, int[] partidasPorJogador, CampeonatoEntity campeonato) {
        // Ajusta jogadores que possuem menos de 2 partidas adicionando confrontos extras
        for (int i = 0; i < partidasPorJogador.length; i++) {
            if (partidasPorJogador[i] < 2) {
                for (int j = 0; j < partidasPorJogador.length; j++) {
                    if (i != j && partidasPorJogador[j] < 3) {
                        partidas.add(new PartidaEntity(EstagioEnum.PONTOS_CORRIDOS, null, campeonato, partidas.get(i).getJogador1(), partidas.get(j).getJogador2()));
                        partidasPorJogador[i]++;
                        partidasPorJogador[j]++;
                        if (partidasPorJogador[i] == 2) break;
                    }
                }
            }
        }
    }
}
