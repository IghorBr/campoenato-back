package ib.app.championship.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter @Setter
public class Classificacao {

    private JogadorEntity jogador;
    private Integer pontos;
    private Integer vitorias;
    private Integer empates;
    private Integer derrotas;
    private BigDecimal pontosPro;
    private BigDecimal pontosContra;
    private BigDecimal saldoPontos;

    public Classificacao(JogadorEntity jogador) {
        this.jogador = jogador;
        this.pontos = 0;
        this.vitorias = 0;
        this.empates = 0;
        this.derrotas = 0;
        this.pontosPro = BigDecimal.ZERO;
        this.pontosContra = BigDecimal.ZERO;
        this.saldoPontos = BigDecimal.ZERO;
    }

    public void adicionarVitoria() {
        this.pontos += 3;
        this.vitorias++;
    }

    public void adicionarEmpate() {
        this.pontos += 1;
        this.empates++;
    }

    public void adicionarDerrota() {
        this.derrotas++;
    }

    public void adicionarPontosPro(BigDecimal gols) {
        this.pontosPro = this.pontosPro.add( gols);
        this.saldoPontos = this.pontosPro.subtract(this.pontosContra);
    }

    public void adicionarPontosContra(BigDecimal gols) {
        this.pontosContra = this.pontosContra.add(gols);
        this.saldoPontos = this.pontosPro.subtract(this.pontosContra);
    }
}
