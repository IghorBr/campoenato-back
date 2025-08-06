package ib.app.championship.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Entity
@Table(name = "JOGADOR")
@Getter @Setter
public class JogadorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOME")
    private String nome;

    @Column(name = "OBSERVACOES")
    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "ID_CAMPEONATO")
    private CampeonatoEntity campeonato;

    public JogadorEntity() {
    }

    public JogadorEntity(String nome, String observacoes) {
        this.nome = nome;
        this.observacoes = observacoes;
    }

    public JogadorEntity(String nome, String observacoes, CampeonatoEntity campeonato) {
        this.nome = nome;
        this.observacoes = observacoes;
        this.campeonato = campeonato;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof JogadorEntity that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "{" + nome + '\'' +
                '}';
    }
}
