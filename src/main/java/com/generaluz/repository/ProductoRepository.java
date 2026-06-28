package com.generaluz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generaluz.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByTituloContainingIgnoreCase(String titulo);
}
