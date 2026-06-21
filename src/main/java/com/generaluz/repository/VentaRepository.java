package com.generaluz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generaluz.entity.Venta;

public interface VentaRepository extends JpaRepository<Venta, Integer> {
    List<Venta> findAllByOrderByFechaDesc();

    List<Venta> findByEstadoVenta_IdOrderByFechaDesc(int estadoVentaId);
}
