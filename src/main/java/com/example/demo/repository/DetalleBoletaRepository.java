package com.example.demo.repository;

import com.example.demo.model.DetalleBoleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleBoletaRepository extends JpaRepository<DetalleBoleta, Long> {
    // Generalmente no se usa mucho este repositorio directamente,
    // ya que los detalles se manejan a través de la Boleta.
}