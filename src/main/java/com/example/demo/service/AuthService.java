package com.example.demo.service;

import com.example.demo.dto.AuthRequest;
import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.model.Role;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private CustomUserDetailsService userDetailsService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        final UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        final String token = jwtUtil.generateToken(userDetails);
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername()).orElseThrow();
        String rol = usuario.getRole().name();

        return new AuthResponse(token, rol);
    }

    // CAMBIO: Ahora devuelve 'Usuario' en lugar de 'void'
    public Usuario register(RegisterRequest request) throws Exception {
        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new Exception("Error: El nombre de usuario ya está en uso.");
        }
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new Exception("Error: El email ya está en uso.");
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(request.getUsername());
        usuario.setEmail(request.getEmail());
        // Encriptamos la contraseña para que el login funcione después
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));

        // Lógica de Descuento
        if (request.getEmail() != null && request.getEmail().endsWith("@duocuc.cl")) {
            usuario.setDescuento(30);
        } else {
            usuario.setDescuento(0);
        }

        // Lógica de Roles
        if (request.getRole() != null && request.getRole().equalsIgnoreCase("VENDEDOR")) {
            usuario.setRole(Role.VENDEDOR);
        } else if (request.getRole() != null && request.getRole().equalsIgnoreCase("ADMINISTRADOR")) {
            usuario.setRole(Role.ADMINISTRADOR);
        } else {
            usuario.setRole(Role.CLIENTE);
        }

        // Retornamos el usuario guardado (con ID y Descuento)
        return usuarioRepository.save(usuario);
    }
}