package ib.app.championship.domain.service;

import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.JogadorEntity;

import java.util.List;
import java.util.Optional;

public interface JogadorService {

    JogadorEntity save(JogadorEntity jogadorEntity);

    Optional<JogadorEntity> findById(Long id);
    List<JogadorEntity> findAll();
    List<JogadorEntity> loadJogadoresByCampeonato(CampeonatoEntity entity);

    void deleteById(Long id);
}
