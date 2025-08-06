package ib.app.championship.api.model.out;

import java.math.BigDecimal;

public record ClassificacaoOut(
        JogadorOut jogador,
        Integer pontos,
        Integer vitorias,
        Integer empates,
        Integer derrotas,
        BigDecimal pontosPro,
        BigDecimal pontosContra,
        BigDecimal saldoPontos
) {
}
