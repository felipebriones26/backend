package com.example.demo.repository;

import com.example.demo.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Aquí podrías agregar métodos de búsqueda personalizados si quisieras
    // Por ejemplo: List<Producto> findByNombre(String nombre);
    // Spring lo implementa solo por el nombre del método.
}