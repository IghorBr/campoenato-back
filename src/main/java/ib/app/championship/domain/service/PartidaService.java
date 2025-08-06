package ib.app.championship.domain.service;

import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.JogadorEntity;
import ib.app.championship.domain.model.PartidaEntity;
import ib.app.championship.domain.model.enums.EstagioEnum;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface PartidaService {

    PartidaEntity save(PartidaEntity partidaEntity);
    List<PartidaEntity> saveAll(List<PartidaEntity> partidas);

    Optional<PartidaEntity> findById(Long id);
    List<PartidaEntity> findAll();
    List<PartidaEntity> loadPartidasByCampeonato(CampeonatoEntity entity);

    void deleteById(Long id);

    List<PartidaEntity> criarPartidasPontosCorridos(CampeonatoEntity campeonato);
    List<PartidaEntity> criarConfrontosMataMata(CampeonatoEntity campeonato, List<JogadorEntity> jogadores, EstagioEnum estagioEnum);
    PartidaEntity finalizarPartida(Long idPartida, BigDecimal pontosJogador1, BigDecimal pontosJogador2);
}
