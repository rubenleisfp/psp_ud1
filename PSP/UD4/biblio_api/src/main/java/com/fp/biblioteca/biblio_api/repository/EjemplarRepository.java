package com.fp.biblioteca.biblio_api.repository;

import java.util.List;

import com.fp.biblioteca.biblio_api.model.Ejemplar;
import com.fp.biblioteca.biblio_api.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;



public interface EjemplarRepository extends JpaRepository<Ejemplar, Long> {
    List<Ejemplar> findByLibro(Libro libro);
}