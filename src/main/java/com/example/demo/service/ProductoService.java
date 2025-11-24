package com.example.demo.service;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Marca esta clase como un Servicio de Spring
public class ProductoService {

    // Inyectamos el Repositorio para poder usarlo
    @Autowired
    private ProductoRepository productoRepository;

    // Método para obtener todos los productos
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }

    // Método para obtener un producto por su ID
    public Optional<Producto> getProductoById(Long id) {
        return productoRepository.findById(id);
    }

    // Método para crear un nuevo producto
    public Producto createProducto(Producto producto) {
        // Aquí podrías agregar lógica de negocio, como validar que el precio no sea 0
        return productoRepository.save(producto);
    }

    // Método para actualizar un producto existente
    public Producto updateProducto(Long id, Producto productoDetails) {
        // 1. Buscamos el producto
        Optional<Producto> optionalProducto = productoRepository.findById(id);

        if (optionalProducto.isPresent()) {
            // 2. Si existe, lo actualizamos
            Producto producto = optionalProducto.get();
            producto.setNombre(productoDetails.getNombre());
            producto.setDescripcion(productoDetails.getDescripcion());
            producto.setPrecio(productoDetails.getPrecio());
            producto.setStock(productoDetails.getStock());
            producto.setCategoria(productoDetails.getCategoria());

            // 3. Guardamos los cambios
            return productoRepository.save(producto);
        } else {
            // Manejar el caso de que el producto no exista
            // (Puedes lanzar una excepción)
            return null;
        }
    }

    // Método para borrar un producto
    public void deleteProducto(Long id) {
        productoRepository.deleteById(id);
    }
}