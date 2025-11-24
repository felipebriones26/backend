package com.example.demo.repository;

import com.example.demo.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Le dice a Spring que esta es una interfaz de Repositorio
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    // JpaRepository<ClaseDelModelo, TipoDeDatoDelID>
    // Con solo esto, ya tienes:
    // .save(categoria) -> Guarda o actualiza
    // .findById(id) -> Busca por ID
    // .findAll() -> Devuelve todas
    // .deleteById(id) -> Borra por ID
}