package com.espe.test.test.controllers;

import com.espe.test.test.model.entities.Libros;
import com.espe.test.test.services.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {

    @Autowired
    private LibroService service;

    // GET /api/v1/libros
    @GetMapping
    public ResponseEntity<List<Libros>> listar() {
        return ResponseEntity.ok(service.buscarTodos());
    }

    // GET /api/v1/libros/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Libros> ver(@PathVariable Long id) {
        Optional<Libros> libroOptional = service.buscarPorId(id);
        return libroOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/v1/libros
    @PostMapping
    public ResponseEntity<Libros> crear(@RequestBody Libros libro) {
        Libros libroDB = service.guardar(libro);
        return ResponseEntity.status(HttpStatus.CREATED).body(libroDB);
    }

    // PUT /api/v1/libros/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@RequestBody Libros libro, @PathVariable Long id) {
        Optional<Libros> libroOptional = service.buscarPorId(id);

        if (libroOptional.isPresent()) {
            Libros libroDB = libroOptional.get();
            libroDB.setTitulo(libro.getTitulo());
            libroDB.setAutor(libro.getAutor());
            libroDB.setGenero(libro.getGenero());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(libroDB));
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE /api/v1/libros/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Libros> libroOptional = service.buscarPorId(id);
        if (libroOptional.isPresent()) {
            service.eliminarPorId(id);
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.notFound().build(); // 404
    }
}