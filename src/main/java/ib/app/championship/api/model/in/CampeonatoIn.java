package ib.app.championship.api.model.in;

import java.util.List;

public record CampeonatoIn(
        String descricao,
        String observacoes,
        List<JogadorIn> jogadores
) {
}
