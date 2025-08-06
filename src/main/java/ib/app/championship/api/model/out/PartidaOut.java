package ib.app.championship.api.model.out;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PartidaOut(
        Long id,
        LocalDateTime data,
        String estagio,
        String observacoes,
        JogadorOut jogador1,
        JogadorOut jogador2,
        Boolean finalizada,
        BigDecimal pontosJogador1,
        BigDecimal pontosJogador2,
        JogadorOut vencedor
) {
}
