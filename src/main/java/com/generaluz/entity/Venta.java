package com.generaluz.entity;


import java.math.BigDecimal;
import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "ventas")
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "detalle_cliente_id", nullable = false)
    private DetalleCliente detalleCliente;

    @Column(name = "fecha", insertable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fecha;

    @Column(precision = 10, scale = 2)
    private BigDecimal total;

    @Column(name = "precio_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio_total;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_venta_id", nullable = false)
    private EstadoVenta estadoVenta;

    // Constructores
    public Venta() {}

    // Getters y Setters base
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public DetalleCliente getDetalleCliente() { return detalleCliente; }
    public void setDetalleCliente(DetalleCliente detalleCliente) { this.detalleCliente = detalleCliente; }

    public Timestamp getFecha() { return fecha; }
    public void setFecha(Timestamp fecha) { this.fecha = fecha; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public BigDecimal getPrecio_total() { return precio_total; }
    public void setPrecio_total(BigDecimal precio_total) { this.precio_total = precio_total; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public EstadoVenta getEstadoVenta() { return estadoVenta; }
    public void setEstadoVenta(EstadoVenta estadoVenta) { this.estadoVenta = estadoVenta; }

    // MÃ©todos Getter/Setter simulados para compatibilidad legacy con JSP
    public int getDetalle_cliente_id() {
        return detalleCliente != null ? detalleCliente.getId() : 0;
    }
    public void setDetalle_cliente_id(int id) {
        if (this.detalleCliente == null) {
            this.detalleCliente = new DetalleCliente();
        }
        this.detalleCliente.setId(id);
    }

    public int getProducto_id() {
        return producto != null ? producto.getId() : 0;
    }
    public void setProducto_id(int id) {
        if (this.producto == null) {
            this.producto = new Producto();
        }
        this.producto.setId(id);
    }

    public int getEstado_venta_id() {
        return estadoVenta != null ? estadoVenta.getId() : 0;
    }
    public void setEstado_venta_id(int id) {
        if (this.estadoVenta == null) {
            this.estadoVenta = new EstadoVenta();
        }
        this.estadoVenta.setId(id);
    }

    public String getNombre_cliente() {
        return detalleCliente != null ? detalleCliente.getNombre() : null;
    }
    public void setNombre_cliente(String s) {}

    public String getEmail_cliente() {
        return detalleCliente != null ? detalleCliente.getEmail() : null;
    }
    public void setEmail_cliente(String s) {}

    public String getTelefono_cliente() {
        return detalleCliente != null ? detalleCliente.getTelefono() : null;
    }
    public void setTelefono_cliente(String s) {}

    public String getTitulo_producto() {
        return producto != null ? producto.getTitulo() : null;
    }
    public void setTitulo_producto(String s) {}

    public String getDescripcion_producto() {
        return producto != null ? producto.getDescripcion() : null;
    }
    public void setDescripcion_producto(String s) {}

    public String getNombre_estado() {
        return estadoVenta != null ? estadoVenta.getNombre() : null;
    }
    public void setNombre_estado(String s) {}
}


