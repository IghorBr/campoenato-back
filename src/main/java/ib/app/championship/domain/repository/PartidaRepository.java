package ib.app.championship.domain.repository;

import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.PartidaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartidaRepository extends JpaRepository<PartidaEntity, Long> {

    @Query("SELECT p FROM PartidaEntity p WHERE p.campeonato = :entity")
    List<PartidaEntity> loadPartidasByCampeonato(CampeonatoEntity entity);
}
