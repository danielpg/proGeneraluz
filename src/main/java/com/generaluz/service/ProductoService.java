package com.generaluz.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.generaluz.entity.Producto;
import com.generaluz.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Transactional(readOnly = true)
    public List<Producto> obtenerTodosProductos() {
        return this.productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Producto> buscarProductosPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return this.productoRepository.findAll();
        }

        return this.productoRepository.findByTituloContainingIgnoreCase(titulo.trim());
    }

    @Transactional
    public void eliminarProducto(int id) {
        this.productoRepository.deleteById(id);
    }

    @Transactional
    public void agregarProducto(String titulo, String descripcion, BigDecimal precio, int stock, String imagen_url, int potencia) {
        Producto producto = new Producto();
        producto.setTitulo(titulo);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setImagen_url(imagen_url);
        producto.setPotencia(potencia);
        this.productoRepository.save(producto);
    }

    @Transactional(readOnly = true)
    public Producto obtenerProductoPorId(int id) {
        return this.productoRepository.findById(id).orElse(null);
    }

    @Transactional
    public void editarProducto(int id, String titulo, String descripcion, BigDecimal precio, int stock, String imagen_url, int potencia) {
        Producto producto = this.productoRepository.findById(id).orElse(null);
        if (producto == null) {
            return;
        }

        producto.setTitulo(titulo);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setImagen_url(imagen_url);
        producto.setPotencia(potencia);
        this.productoRepository.save(producto);
    }
}


