package ib.app.championship.api.mapper;

import ib.app.championship.api.model.in.CampeonatoIn;
import ib.app.championship.api.model.out.CampeonatoOut;
import ib.app.championship.api.model.out.ClassificacaoOut;
import ib.app.championship.domain.model.CampeonatoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class CampeonatoMapper {
    private final JogadorMapper jogadorMapper;
    private final PartidaMapper partidaMapper;
    private final ClassificacaoMapper classificacaoMapper;

    public Function<CampeonatoEntity, CampeonatoOut> toOut() {
        return campeonato -> {
            var jogadores = campeonato.getJogadores().stream()
                    .map(this.jogadorMapper.toOut())
                    .toList();

            var partidas = campeonato.getPartidas().stream()
                    .map(this.partidaMapper.toOut())
                    .toList();

            var classificacoes = Objects.nonNull(campeonato.getClassificacao()) ? campeonato.getClassificacao().stream()
                    .map(this.classificacaoMapper.toOut())
                    .toList() : new ArrayList<ClassificacaoOut>();

            return new CampeonatoOut(
                    campeonato.getId(),
                    campeonato.getDescricao(),
                    campeonato.getDataInicio(),
                    campeonato.getObservacoes(),
                    jogadores,
                    partidas,
                    classificacoes,
                    campeonato.getFaseCampeonato().getDescricao(),
                    Objects.nonNull(campeonato.getVencedor()) ? this.jogadorMapper.toOut().apply(campeonato.getVencedor()) : null
            );
        };
    }

    public Function<CampeonatoIn, CampeonatoEntity> toEntity() {
        return campeonatoIn -> {
            var jogadores = campeonatoIn.jogadores().stream().map(this.jogadorMapper.toEntity()).toList();
            return new CampeonatoEntity(
                    campeonatoIn.descricao(),
                    campeonatoIn.observacoes(),
                    jogadores
            );
        };
    }
}
