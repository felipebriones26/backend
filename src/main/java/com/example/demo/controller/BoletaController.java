package com.example.demo.controller;

import com.example.demo.dto.PurchaseRequest;
import com.example.demo.model.Boleta;
import com.example.demo.repository.BoletaRepository;
import com.example.demo.service.BoletaService; // Importar el servicio
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/boletas")
@CrossOrigin(origins = "*") // O tu configuración CORS específica
public class BoletaController {

    @Autowired
    private BoletaRepository boletaRepository;

    @Autowired
    private BoletaService boletaService; // Necesitamos inyectar el servicio

    // 1. Listar todas las boletas (Solo Admin y Vendedor)
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'VENDEDOR')")
    public List<Boleta> getAllBoletas() {
        return boletaRepository.findAll();
    }

    // 2. CREAR UNA VENTA (Este es el método que te faltaba o fallaba)
    // Debe ser público o accesible para cualquier usuario autenticado (CLIENTE incluido)
    @PostMapping
    public ResponseEntity<?> crearBoleta(@RequestBody PurchaseRequest request, Authentication authentication) {
        try {
            // Obtenemos el nombre de usuario del token JWT automáticamente
            String username = authentication.getName();

            // Llamamos al servicio para procesar la compra
            Boleta nuevaBoleta = boletaService.generarVenta(username, request.getItems());

            return ResponseEntity.ok(nuevaBoleta);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al procesar la venta: " + e.getMessage());
        }
    }
}