package dev.henriquesbraga.testmaker.repository;

import dev.henriquesbraga.testmaker.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotaRepository extends JpaRepository<Nota, Long> {
}
