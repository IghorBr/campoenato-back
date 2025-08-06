package ib.app.championship.domain.service.impl;

import ib.app.championship.domain.model.CampeonatoEntity;
import ib.app.championship.domain.model.JogadorEntity;
import ib.app.championship.domain.repository.JogadorRepository;
import ib.app.championship.domain.service.JogadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JogadorServiceImpl implements JogadorService {
    private final JogadorRepository jogadorRepository;

    @Override
    public JogadorEntity save(JogadorEntity jogadorEntity) {
        return this.jogadorRepository.save(jogadorEntity);
    }

    @Override
    public Optional<JogadorEntity> findById(Long id) {
        return this.jogadorRepository.findById(id);
    }

    @Override
    public List<JogadorEntity> findAll() {
        return this.jogadorRepository.findAll();
    }

    @Override
    public List<JogadorEntity> loadJogadoresByCampeonato(CampeonatoEntity entity) {
        return this.jogadorRepository.loadJogadoresByCampeonato(entity);
    }

    @Override
    public void deleteById(Long id) {
        this.jogadorRepository.deleteById(id);
    }
}
