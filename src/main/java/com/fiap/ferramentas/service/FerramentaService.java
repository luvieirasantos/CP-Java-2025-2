package com.fiap.ferramentas.service;

import com.fiap.ferramentas.model.Ferramenta;
import com.fiap.ferramentas.repository.FerramentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FerramentaService {

    private final FerramentaRepository repository;

    public FerramentaService(FerramentaRepository repository) {
        this.repository = repository;
    }

    public List<Ferramenta> findAll() {
        return repository.findAll();
    }

    public Optional<Ferramenta> findById(Long id) {
        return repository.findById(id);
    }

    public Ferramenta save(Ferramenta ferramenta) {
        return repository.save(ferramenta);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
