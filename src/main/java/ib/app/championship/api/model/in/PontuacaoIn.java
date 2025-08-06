package ib.app.championship.api.model.in;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record PontuacaoIn(
        @NotNull @PositiveOrZero BigDecimal pontosJogador1,
        @NotNull @PositiveOrZero BigDecimal pontosJogador2
) {
}
