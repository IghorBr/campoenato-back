package ib.app.championship.api.mapper;

import ib.app.championship.api.model.out.PartidaOut;
import ib.app.championship.domain.model.PartidaEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class PartidaMapper {
    private final JogadorMapper jogadorMapper;

    public Function<PartidaEntity, PartidaOut> toOut() {
        return partidaEntity -> new PartidaOut(
                partidaEntity.getId(),
                partidaEntity.getData(),
                partidaEntity.getEstagio().getDescricao(),
                partidaEntity.getObservacoes(),
                this.jogadorMapper.toOut().apply(partidaEntity.getJogador1()),
                this.jogadorMapper.toOut().apply(partidaEntity.getJogador2()),
                partidaEntity.getFinalizada(),
                partidaEntity.getPontosJogador1(),
                partidaEntity.getPontosJogador2(),
                Objects.nonNull(partidaEntity.getVencedor()) ? this.jogadorMapper.toOut().apply(partidaEntity.getVencedor()) : null
        );
    }
}
