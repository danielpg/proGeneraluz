package com.generaluz.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.generaluz.entity.Mensaje;
import com.generaluz.entity.Producto;
import com.generaluz.service.DetalleClienteService;
import com.generaluz.service.MensajeService;
import com.generaluz.service.ProductoService;
import com.generaluz.service.VentaService;

@Controller
@RequestMapping("/IndexController")
public class IndexController {

    private final ProductoService productoService;
    private final MensajeService mensajeService;
    private final VentaService ventaService;
    private final DetalleClienteService detalleClienteService;

    public IndexController(
            ProductoService productoService,
            MensajeService mensajeService,
            VentaService ventaService,
            DetalleClienteService detalleClienteService) {
        this.productoService = productoService;
        this.mensajeService = mensajeService;
        this.ventaService = ventaService;
        this.detalleClienteService = detalleClienteService;
    }

    @GetMapping
    public String handleGet(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) Integer id,
            Model model) {
        try {
            if ("productos".equals(action)) {
                List<Producto> lista = this.productoService.obtenerTodosProductos();
                model.addAttribute("lista", lista);
                return "productos";
            }

            if ("verProducto".equals(action)) {
                Producto producto = this.productoService.obtenerProductoPorId(id);
                if (producto == null) {
                    return "redirect:/IndexController?action=productos";
                }

                model.addAttribute("p", producto);
                return "producto-detalle";
            }

            return "redirect:/";
        } catch (Exception e) {
            return "redirect:/IndexController?action=productos";
        }
    }

    @PostMapping(params = "action=enviarMensaje")
    public String enviarMensaje(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam(required = false) String telefono,
            @RequestParam String mensaje) {
        try {
            Mensaje nuevoMensaje = new Mensaje();
            nuevoMensaje.setNombre(nombre);
            nuevoMensaje.setEmail(email);
            nuevoMensaje.setTelefono(telefono);
            nuevoMensaje.setMensaje(mensaje);
            this.mensajeService.addMensaje(nuevoMensaje);
            return "redirect:/mensajes?success=true";
        } catch (Exception e) {
            return "redirect:/mensajes?error=true";
        }
    }

    @PostMapping(params = "action=procesarCompra")
    public ResponseEntity<String> procesarCompra(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam(required = false) String telefono,
            @RequestParam int productoId) {
        try {
            Producto producto = this.productoService.obtenerProductoPorId(productoId);
            if (producto == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("error_product");
            }

            int detalleClienteId = this.detalleClienteService.agregarDetalle(nombre, email, telefono);
            this.ventaService.agregarVenta(detalleClienteId, producto.getPrecio(), producto.getPrecio(), productoId, 1);
            return ResponseEntity.ok("success");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("error_exception");
        }
    }
}

