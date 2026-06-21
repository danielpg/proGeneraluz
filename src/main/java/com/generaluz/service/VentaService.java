package com.generaluz.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.generaluz.entity.DetalleCliente;
import com.generaluz.entity.EstadoVenta;
import com.generaluz.entity.Producto;
import com.generaluz.entity.Venta;
import com.generaluz.repository.DetalleClienteRepository;
import com.generaluz.repository.EstadoVentaRepository;
import com.generaluz.repository.ProductoRepository;
import com.generaluz.repository.VentaRepository;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final DetalleClienteRepository detalleClienteRepository;
    private final ProductoRepository productoRepository;
    private final EstadoVentaRepository estadoVentaRepository;

    public VentaService(
            VentaRepository ventaRepository,
            DetalleClienteRepository detalleClienteRepository,
            ProductoRepository productoRepository,
            EstadoVentaRepository estadoVentaRepository) {
        this.ventaRepository = ventaRepository;
        this.detalleClienteRepository = detalleClienteRepository;
        this.productoRepository = productoRepository;
        this.estadoVentaRepository = estadoVentaRepository;
    }

    @Transactional(readOnly = true)
    public List<Venta> obtenerTodasVentas() {
        return this.ventaRepository.findAllByOrderByFechaDesc();
    }

    @Transactional(readOnly = true)
    public List<Venta> obtenerVentasFiltradas(Integer estadoId) {
        if (estadoId != null && estadoId > 0) {
            return this.ventaRepository.findByEstadoVenta_IdOrderByFechaDesc(estadoId);
        }
        return this.ventaRepository.findAllByOrderByFechaDesc();
    }

    @Transactional(readOnly = true)
    public Venta obtenerVentaPorId(int id) {
        return this.ventaRepository.findById(id).orElse(null);
    }

    @Transactional
    public void actualizarEstadoVenta(int id, int estado_venta_id) {
        Venta venta = this.ventaRepository.findById(id).orElse(null);
        EstadoVenta estadoVenta = this.estadoVentaRepository.findById(estado_venta_id).orElse(null);
        if (venta == null || estadoVenta == null) {
            return;
        }

        venta.setEstadoVenta(estadoVenta);
        this.ventaRepository.save(venta);
    }

    @Transactional
    public void eliminarVenta(int id) {
        this.ventaRepository.deleteById(id);
    }

    @Transactional
    public void agregarVenta(int detalle_cliente_id, BigDecimal total, BigDecimal precio_total, int producto_id, int estado_venta_id) {
        DetalleCliente detalleCliente = this.detalleClienteRepository.findById(detalle_cliente_id).orElse(null);
        Producto producto = this.productoRepository.findById(producto_id).orElse(null);
        EstadoVenta estadoVenta = this.estadoVentaRepository.findById(estado_venta_id).orElse(null);
        if (detalleCliente == null || producto == null || estadoVenta == null) {
            return;
        }

        Venta venta = new Venta();
        venta.setDetalleCliente(detalleCliente);
        venta.setTotal(total);
        venta.setPrecio_total(precio_total);
        venta.setProducto(producto);
        venta.setEstadoVenta(estadoVenta);
        this.ventaRepository.save(venta);
    }
}


