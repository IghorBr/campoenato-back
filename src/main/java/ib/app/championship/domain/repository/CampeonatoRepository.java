package ib.app.championship.domain.repository;

import ib.app.championship.domain.model.CampeonatoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampeonatoRepository extends JpaRepository<CampeonatoEntity, Long> {
}
