package com.generaluz.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.generaluz.entity.EstadoVenta;
import com.generaluz.repository.EstadoVentaRepository;

@Service
public class EstadoVentaService {

    private final EstadoVentaRepository estadoVentaRepository;

    public EstadoVentaService(EstadoVentaRepository estadoVentaRepository) {
        this.estadoVentaRepository = estadoVentaRepository;
    }

    @Transactional(readOnly = true)
    public List<EstadoVenta> obtenerTodosEstados() {
        return this.estadoVentaRepository.findAll();
    }
}
