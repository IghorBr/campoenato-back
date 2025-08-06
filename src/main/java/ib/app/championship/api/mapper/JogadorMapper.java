package ib.app.championship.api.mapper;

import ib.app.championship.api.model.in.JogadorIn;
import ib.app.championship.api.model.out.JogadorOut;
import ib.app.championship.domain.model.JogadorEntity;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class JogadorMapper {

    public Function<JogadorEntity, JogadorOut> toOut() {
        return jogadorEntity -> new JogadorOut(
                jogadorEntity.getId(),
                jogadorEntity.getNome(),
                jogadorEntity.getObservacoes()
        );
    }

    public Function<JogadorIn, JogadorEntity> toEntity() {
        return jogadorIn -> new JogadorEntity(
                jogadorIn.nome(),
                jogadorIn.observacoes()
        );
    }
}
