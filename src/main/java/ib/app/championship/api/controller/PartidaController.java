package ib.app.championship.api.controller;

import ib.app.championship.api.mapper.PartidaMapper;
import ib.app.championship.api.model.in.PontuacaoIn;
import ib.app.championship.api.model.out.PartidaOut;
import ib.app.championship.domain.model.PartidaEntity;
import ib.app.championship.domain.service.PartidaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/partidas")
@RequiredArgsConstructor
public class PartidaController {
    private final PartidaService partidaService;
    private final PartidaMapper partidaMapper;

    @PatchMapping("/{id}")
    public ResponseEntity<PartidaOut> atualizarPontuacao(@RequestBody @Valid PontuacaoIn in, @PathVariable Long id) {
        PartidaEntity partida = this.partidaService.finalizarPartida(id, in.pontosJogador1(), in.pontosJogador2());
        return ResponseEntity.ok(this.partidaMapper.toOut().apply(partida));
    }
}
