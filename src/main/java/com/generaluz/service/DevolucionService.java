package com.generaluz.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.generaluz.entity.Devolucion;
import com.generaluz.entity.Venta;
import com.generaluz.repository.DevolucionRepository;
import com.generaluz.repository.VentaRepository;

@Service
public class DevolucionService {

    private final DevolucionRepository devolucionRepository;
    private final VentaRepository ventaRepository;

    public DevolucionService(DevolucionRepository devolucionRepository, VentaRepository ventaRepository) {
        this.devolucionRepository = devolucionRepository;
        this.ventaRepository = ventaRepository;
    }

    @Transactional(readOnly = true)
    public List<Devolucion> obtenerTodasDevoluciones() {
        return this.devolucionRepository.findAllByOrderByFechaDesc();
    }

    @Transactional(readOnly = true)
    public Devolucion obtenerDevolucionPorId(int id) {
        return this.devolucionRepository.findById(id).orElse(null);
    }

    @Transactional
    public boolean registrarDevolucion(int ventaId, String motivo, Devolucion.Estado estado) {
        Venta venta = this.ventaRepository.findById(ventaId).orElse(null);
        if (venta == null) {
            return false;
        }

        Devolucion devolucion = new Devolucion();
        devolucion.setVenta(venta);
        devolucion.setMotivo(motivo);
        devolucion.setMonto(venta.getPrecio_total());
        devolucion.setEstado(estado != null ? estado : Devolucion.Estado.Solicitada);
        this.devolucionRepository.save(devolucion);
        return true;
    }

    @Transactional
    public boolean actualizarEstadoDevolucion(int id, Devolucion.Estado estado) {
        Devolucion devolucion = this.devolucionRepository.findById(id).orElse(null);
        if (devolucion == null || estado == null) {
            return false;
        }

        devolucion.setEstado(estado);
        this.devolucionRepository.save(devolucion);
        return true;
    }
}
