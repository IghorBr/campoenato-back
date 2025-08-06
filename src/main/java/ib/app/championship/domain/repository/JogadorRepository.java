package ib.app.championship.domain.repository;

import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.JogadorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JogadorRepository extends JpaRepository<JogadorEntity, Long> {

    @Query("SELECT j FROM JogadorEntity j WHERE j.campeonato = :entity")
    List<JogadorEntity> loadJogadoresByCampeonato(CampeonatoEntity entity);
}
