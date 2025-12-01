package com.espe.test.test.repositories;

import com.espe.test.test.model.entities.Libros;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libros, Long> {
}