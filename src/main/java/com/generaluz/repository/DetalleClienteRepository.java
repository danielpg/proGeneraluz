package com.generaluz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generaluz.entity.DetalleCliente;

public interface DetalleClienteRepository extends JpaRepository<DetalleCliente, Integer> {
}
