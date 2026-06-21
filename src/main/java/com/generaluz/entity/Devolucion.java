package com.generaluz.entity;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "devolucion")
public class Devolucion {

    public enum Estado {
        Solicitada,
        Aprobada,
        Rechazada,
        Completada
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "venta_id", nullable = false)
    private Venta venta;

    @Column(name = "fecha", insertable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fecha;

    @Column(columnDefinition = "TEXT")
    private String motivo;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "ENUM('Solicitada','Aprobada','Rechazada','Completada') DEFAULT 'Solicitada'")
    private Estado estado = Estado.Solicitada;

    public Devolucion() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Venta getVenta() { return venta; }
    public void setVenta(Venta venta) { this.venta = venta; }

    public Timestamp getFecha() { return fecha; }
    public void setFecha(Timestamp fecha) { this.fecha = fecha; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    public int getVenta_id() {
        return venta != null ? venta.getId() : 0;
    }

    public void setVenta_id(int id) {
        if (this.venta == null) {
            this.venta = new Venta();
        }
        this.venta.setId(id);
    }

    public String getNombre_cliente() {
        return venta != null ? venta.getNombre_cliente() : null;
    }

    public String getTitulo_producto() {
        return venta != null ? venta.getTitulo_producto() : null;
    }

    public BigDecimal getPrecio_total() {
        return venta != null ? venta.getPrecio_total() : null;
    }
}
