package com.example.demo.repository;

import com.example.demo.model.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoletaRepository extends JpaRepository<Boleta, Long> {
    // Podrías agregar un método para buscar todas las boletas de un usuario
    // List<Boleta> findByUsuarioId(Long usuarioId);
}