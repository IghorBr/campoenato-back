package ib.app.championship.api.controller;

import ib.app.championship.api.mapper.CampeonatoMapper;
import ib.app.championship.api.model.in.CampeonatoIn;
import ib.app.championship.api.model.out.CampeonatoOut;
import ib.app.championship.domain.exception.ObjetoNaoEncontradoException;
import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.Classificacao;
import ib.app.championship.domain.service.CampeonatoService;
import ib.app.championship.domain.service.JogadorService;
import ib.app.championship.domain.service.PartidaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/campeonatos")
@RequiredArgsConstructor
public class CampeonatoController {
    private final CampeonatoMapper campeonatoMapper;
    private final CampeonatoService campeonatoService;
    private final PartidaService partidaService;
    private final JogadorService jogadorService;

    @GetMapping
    public ResponseEntity<List<CampeonatoOut>> findAll() {
        List<CampeonatoEntity> campeonatos = this.campeonatoService.findAll();

        campeonatos.forEach(c -> {
                    List<Classificacao> classificacoes = this.campeonatoService.gerarClassificacao(c.getId());

                    c.setClassificacao(classificacoes);
                    c.setJogadores(this.jogadorService.loadJogadoresByCampeonato(c));
                    c.setPartidas(this.partidaService.loadPartidasByCampeonato(c));
                });

        List<CampeonatoOut> outs = campeonatos.stream().map(this.campeonatoMapper.toOut()).toList();
        return ResponseEntity.ok(outs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CampeonatoOut> findById(@PathVariable Long id) {
        CampeonatoEntity campeonato = this.campeonatoService
                .findById(id)
                .orElseThrow(() -> new ObjetoNaoEncontradoException("Campeonato não encontrado"));

        List<Classificacao> classificacoes = this.campeonatoService.gerarClassificacao(id);
        campeonato.setJogadores(this.jogadorService.loadJogadoresByCampeonato(campeonato));
        campeonato.setPartidas(this.partidaService.loadPartidasByCampeonato(campeonato));
        campeonato.setClassificacao(classificacoes);

        CampeonatoOut out = this.campeonatoMapper.toOut().apply(campeonato);
        return ResponseEntity.ok(out);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CampeonatoOut> mataMata(@PathVariable Long id) {
        CampeonatoEntity campeonato = this.campeonatoService.mataMata(id);

        List<Classificacao> classificacoes = this.campeonatoService.gerarClassificacao(id);
        campeonato.setJogadores(this.jogadorService.loadJogadoresByCampeonato(campeonato));
        campeonato.setPartidas(this.partidaService.loadPartidasByCampeonato(campeonato));
        campeonato.setClassificacao(classificacoes);

        CampeonatoOut out = this.campeonatoMapper.toOut().apply(campeonato);
        return ResponseEntity.ok(out);
    }

    @PostMapping
    public ResponseEntity<CampeonatoOut> create(@RequestBody CampeonatoIn in) {
        CampeonatoEntity entity = this.campeonatoMapper.toEntity().apply(in);
        entity = this.campeonatoService.criarCampeonato(entity);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(entity.getId())
                .toUri();

        CampeonatoOut out = this.campeonatoMapper.toOut().apply(entity);
        return ResponseEntity.created(location).body(out);
    }

}
