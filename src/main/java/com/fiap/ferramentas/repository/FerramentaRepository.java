package com.fiap.ferramentas.repository;

import com.fiap.ferramentas.model.Ferramenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FerramentaRepository extends JpaRepository<Ferramenta, Long> {
}
