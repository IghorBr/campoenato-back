package ib.app.championship.domain.model;

import ib.app.championship.domain.model.enums.EstagioEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "CAMPEONATO")
@Getter @Setter
public class CampeonatoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "DESCRICAO")
    private String descricao;

    @Column(name = "DATA_INICIO")
    private LocalDateTime dataInicio;

    @Column(name = "OBSERVACOES")
    private String observacoes;

    @OneToMany(mappedBy = "campeonato")
    private List<JogadorEntity> jogadores = new ArrayList<>();

    @OneToMany(mappedBy = "campeonato")
    private List<PartidaEntity> partidas = new ArrayList<>();

    @Transient
    private List<Classificacao> classificacao;

    public CampeonatoEntity() {
    }

    public CampeonatoEntity(String descricao, String observacoes, List<JogadorEntity> jogadores) {
        this.descricao = descricao;
        this.dataInicio = LocalDateTime.now();
        this.observacoes = observacoes;
        this.jogadores = jogadores;
    }

    public CampeonatoEntity(String descricao, String observacoes) {
        this.dataInicio = LocalDateTime.now();

        this.descricao = descricao;
        this.observacoes = observacoes;
    }

    public List<PartidaEntity> getPartidasByJogador(JogadorEntity jogador) {
        return this.partidas.stream()
                .filter(partida -> partida.getJogador1().equals(jogador) || partida.getJogador2().equals(jogador))
                .toList();
    }

    public boolean finalizouPontosCorridos() {
        return this.partidas.stream().noneMatch(p -> p.getEstagio() == EstagioEnum.PONTOS_CORRIDOS && !p.getFinalizada());
    }

    public EstagioEnum getFaseCampeonato() {
        for (EstagioEnum estagio : EstagioEnum.values()) {
            boolean existePartidaNaoFinalizada = this.partidas.stream()
                    .anyMatch(p -> p.getEstagio() == estagio && !p.getFinalizada());

            if (existePartidaNaoFinalizada) {
                return estagio;
            }
        }

        if (this.partidas.stream().anyMatch(p -> p.getEstagio() == EstagioEnum.FINAL))
            return EstagioEnum.FINAL;
        else if (this.partidas.stream().anyMatch(p -> p.getEstagio() == EstagioEnum.SEMIFINAL))
            return EstagioEnum.SEMIFINAL;
        else if (this.partidas.stream().anyMatch(p -> p.getEstagio() == EstagioEnum.QUARTAS))
            return EstagioEnum.QUARTAS;
        else if (this.partidas.stream().anyMatch(p -> p.getEstagio() == EstagioEnum.OITAVAS))
            return EstagioEnum.OITAVAS;
        else return EstagioEnum.PONTOS_CORRIDOS;
    }

    public JogadorEntity getVencedor() {
        if (this.getFaseCampeonato() != EstagioEnum.FINAL)
            return null;

        return this.partidas
                .stream()
                .filter(p -> p.getEstagio() == EstagioEnum.FINAL && p.getFinalizada())
                .map(PartidaEntity::getVencedor)
                .findFirst().
                orElse(null);
    }
}
