package com.generaluz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generaluz.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
