package com.espe.test.test.services;

import com.espe.test.test.model.entities.Libros;
import com.espe.test.test.repositories.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepo;

    @Override
    @Transactional(readOnly = true)
    public List<Libros> buscarTodos() {
        return libroRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Libros> buscarPorId(Long id) {
        return libroRepo.findById(id);
    }

    @Override
    @Transactional
    public Libros guardar(Libros libro) {
        return libroRepo.save(libro);
    }

    @Override
    @Transactional
    public void eliminarPorId(Long id) {
        libroRepo.deleteById(id);
    }
}