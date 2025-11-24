package com.example.demo.repository;

import com.example.demo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Este lo usamos para el Login (buscar usuario)
    Optional<Usuario> findByUsername(String username);

    // --- ESTOS SON LOS QUE TE FALTABAN ---
    // Spring necesita verlos aquí para saber que existen
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
}