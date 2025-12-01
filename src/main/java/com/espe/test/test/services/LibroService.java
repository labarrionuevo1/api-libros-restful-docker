package com.espe.test.test.services;

import com.espe.test.test.model.entities.Libros;

import java.util.List;
import java.util.Optional;

public interface LibroService {

    List<Libros> buscarTodos();

    Optional<Libros> buscarPorId(Long id);

    Libros guardar(Libros libro);

    void eliminarPorId(Long id);
}