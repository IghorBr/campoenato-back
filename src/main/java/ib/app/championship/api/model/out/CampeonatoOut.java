package ib.app.championship.api.model.out;

import java.time.LocalDateTime;
import java.util.List;

public record CampeonatoOut(
        Long id,
        String descricao,
        LocalDateTime dataInicio,
        String observacoes,
        List<JogadorOut> jogadores,
        List<PartidaOut> partidas,
        List<ClassificacaoOut> classificacao,
        String estagioAtual,
        JogadorOut vencedor
) {
}
