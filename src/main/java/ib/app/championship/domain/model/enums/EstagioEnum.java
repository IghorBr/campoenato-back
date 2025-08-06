package ib.app.championship.domain.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum EstagioEnum {

    PONTOS_CORRIDOS("Pontos Corridos"),
    OITAVAS("Oitavas de Final"),
    QUARTAS("Quartas de Final"),
    SEMIFINAL("Semifinais"),
    FINAL("Final");

    private final String descricao;
}
