package com.example.demo.service;

import com.example.demo.dto.CartItemDto;
import com.example.demo.model.Boleta;
import com.example.demo.model.DetalleBoleta;
import com.example.demo.model.Producto;
import com.example.demo.model.Usuario;
import com.example.demo.repository.BoletaRepository;
import com.example.demo.repository.DetalleBoletaRepository;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BoletaService {

    @Autowired private BoletaRepository boletaRepository;
    @Autowired private DetalleBoletaRepository detalleRepository;
    @Autowired private ProductoRepository productoRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    @Transactional
    public Boleta generarVenta(String username, List<CartItemDto> itemsCarrito) throws Exception {

        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new Exception("Usuario no encontrado"));

        Boleta boleta = new Boleta();
        boleta.setUsuario(usuario);
        boleta.setFecha(LocalDateTime.now());
        boleta = boletaRepository.save(boleta);

        double subtotal = 0;
        List<DetalleBoleta> detalles = new ArrayList<>();

        for (CartItemDto item : itemsCarrito) {
            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new Exception("Producto no encontrado ID: " + item.getProductoId()));

            if (producto.getStock() < item.getCantidad()) {
                throw new Exception("Stock insuficiente para: " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);

            DetalleBoleta detalle = new DetalleBoleta();
            detalle.setBoleta(boleta);
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalles.add(detalle);

            subtotal += (producto.getPrecio() * item.getCantidad());
        }

        // --- APLICAR DESCUENTO ---
        double descuento = 0;
        if (usuario.getDescuento() > 0) {
            descuento = subtotal * (usuario.getDescuento() / 100.0);
        }
        double totalFinal = subtotal - descuento;
        // -------------------------

        detalleRepository.saveAll(detalles);
        boleta.setTotal(totalFinal); // Guardamos el total con descuento aplicado
        boleta.setDetalles(detalles);

        return boletaRepository.save(boleta);
    }
}