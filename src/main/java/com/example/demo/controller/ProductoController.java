package com.example.demo.controller;

import com.example.demo.model.Producto;
import com.example.demo.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
// ¡IMPORTACIÓN NUEVA!
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/productos") // Ruta base versionada
@CrossOrigin(origins = "*") // Permite peticiones desde cualquier frontend (para desarrollo)
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // --- Endpoint para OBTENER TODOS (GET) ---
    // Este sigue siendo público, como definimos en SecurityConfig
    @GetMapping
    public List<Producto> getAllProductos() {
        return productoService.getAllProductos();
    }

    // --- Endpoint para OBTENER POR ID (GET) ---
    // Este también es público
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Long id) {
        Optional<Producto> producto = productoService.getProductoById(id);

        return producto.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // --- Endpoint para CREAR (POST) ---
    // ¡PROTEGIDO! Solo para administradores.
    @PostMapping
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Producto createProducto(@RequestBody Producto producto) {
        return productoService.createProducto(producto);
    }

    // --- Endpoint para ACTUALIZAR (PUT) ---
    // ¡PROTEGIDO! Solo para administradores.
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @RequestBody Producto productoDetails) {
        Producto updatedProducto = productoService.updateProducto(id, productoDetails);
        if (updatedProducto != null) {
            return ResponseEntity.ok(updatedProducto); // Devuelve 200 OK
        } else {
            return ResponseEntity.notFound().build(); // Devuelve 404 Not Found
        }
    }


    @DeleteMapping("/{id}")
    // Asegúrate que diga 'ADMINISTRADOR' (tal cual como lo definiste en tu Enum Role)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
}