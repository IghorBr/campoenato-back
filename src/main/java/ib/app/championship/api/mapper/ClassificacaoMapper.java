package ib.app.championship.api.mapper;

import ib.app.championship.api.model.out.ClassificacaoOut;
import ib.app.championship.domain.model.Classificacao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class ClassificacaoMapper {
    private final JogadorMapper jogadorMapper;

    public Function<Classificacao, ClassificacaoOut> toOut() {
        return classificacao -> new ClassificacaoOut(
                this.jogadorMapper.toOut().apply(classificacao.getJogador()),
                classificacao.getPontos(),
                classificacao.getVitorias(),
                classificacao.getEmpates(),
                classificacao.getDerrotas(),
                classificacao.getPontosPro(),
                classificacao.getPontosContra(),
                classificacao.getSaldoPontos()
        );
    }
}
