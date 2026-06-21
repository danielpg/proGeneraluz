package com.generaluz.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.generaluz.entity.DetalleCliente;
import com.generaluz.repository.DetalleClienteRepository;

@Service
public class DetalleClienteService {

    private final DetalleClienteRepository detalleClienteRepository;

    public DetalleClienteService(DetalleClienteRepository detalleClienteRepository) {
        this.detalleClienteRepository = detalleClienteRepository;
    }

    @Transactional(readOnly = true)
    public List<DetalleCliente> obtenerTodosDetalles() {
        return this.detalleClienteRepository.findAll();
    }

    @Transactional
    public void eliminarDetalle(int id) {
        this.detalleClienteRepository.deleteById(id);
    }

    @Transactional
    public int agregarDetalle(String nombre, String email, String telefono) {
        DetalleCliente detalleCliente = new DetalleCliente();
        detalleCliente.setNombre(nombre);
        detalleCliente.setEmail(email);
        detalleCliente.setTelefono(telefono);
        return this.detalleClienteRepository.save(detalleCliente).getId();
    }
}
