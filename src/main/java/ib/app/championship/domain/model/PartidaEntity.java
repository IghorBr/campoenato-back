package ib.app.championship.domain.model;

import ib.app.championship.domain.model.enums.EstagioEnum;
import ib.app.championship.util.Utils;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "PARTIDA")
@Getter @Setter
public class PartidaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "DATA")
    private LocalDateTime data;

    @Column(name = "ESTAGIO")
    @Enumerated(EnumType.STRING)
    private EstagioEnum estagio;

    @Column(name = "OBSERVACOES")
    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "ID_CAMPEONATO")
    private CampeonatoEntity campeonato;

    @OneToOne
    @JoinColumn(name = "JOGADOR1")
    private JogadorEntity jogador1;

    @OneToOne
    @JoinColumn(name = "JOGADOR2")
    private JogadorEntity jogador2;

    @Column(name = "FINALIZADA")
    private Boolean finalizada = false;

    @Column(name = "PONTOS_JOGADOR1")
    private BigDecimal pontosJogador1 = BigDecimal.ZERO;

    @Column(name = "PONTOS_JOGADOR2")
    private BigDecimal pontosJogador2 = BigDecimal.ZERO;

    public PartidaEntity() {
    }

    public PartidaEntity(EstagioEnum estagio, String observacoes, CampeonatoEntity campeonato, JogadorEntity jogador1, JogadorEntity jogador2) {
        this.data = LocalDateTime.now();

        this.estagio = estagio;
        this.observacoes = observacoes;
        this.campeonato = campeonato;
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
    }

    public JogadorEntity getVencedor() {
        if (Utils.igual(this.pontosJogador1, this.pontosJogador2)) {
            return null;
        }
        return Utils.maiorQue(this.pontosJogador1, this.pontosJogador2) ? this.jogador1 : this.jogador2;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PartidaEntity that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "PartidaEntity{" +
                jogador1 +
                " vs " + jogador2 +
                '}';
    }
}
