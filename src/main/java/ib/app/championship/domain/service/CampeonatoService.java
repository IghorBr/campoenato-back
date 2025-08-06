package ib.app.championship.domain.service;

import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.Classificacao;

import java.util.List;
import java.util.Optional;

public interface CampeonatoService {

    CampeonatoEntity save(CampeonatoEntity campeonatoEntity);

    Optional<CampeonatoEntity> findById(Long id);
    List<CampeonatoEntity> findAll();

    void deleteById(Long id);

    CampeonatoEntity criarCampeonato(CampeonatoEntity campeonatoEntity);
    CampeonatoEntity mataMata(Long id);
    List<Classificacao> gerarClassificacao(Long id);
}
