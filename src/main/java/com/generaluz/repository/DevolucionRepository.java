package com.generaluz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generaluz.entity.Devolucion;

public interface DevolucionRepository extends JpaRepository<Devolucion, Integer> {
    List<Devolucion> findAllByOrderByFechaDesc();
}
