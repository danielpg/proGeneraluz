package com.generaluz.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.generaluz.entity.Devolucion;
import com.generaluz.entity.Venta;
import com.generaluz.service.DevolucionService;
import com.generaluz.service.VentaService;

@Controller
@RequestMapping("/AdminDevolucionController")
public class AdminDevolucionController {

    private final DevolucionService devolucionService;
    private final VentaService ventaService;

    public AdminDevolucionController(DevolucionService devolucionService, VentaService ventaService) {
        this.devolucionService = devolucionService;
        this.ventaService = ventaService;
    }

    @GetMapping
    public String handleGet(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) Integer id,
            Model model) {
        try {
            if ("create".equals(action)) {
                List<Venta> ventas = this.ventaService.obtenerTodasVentas();
                model.addAttribute("ventas", ventas);
                model.addAttribute("estados", Devolucion.Estado.values());
                model.addAttribute("active", "devoluciones");
                return "adminDevolucionCreate";
            }

            if ("edit".equals(action)) {
                Devolucion devolucion = this.devolucionService.obtenerDevolucionPorId(id);
                model.addAttribute("devolucion", devolucion);
                model.addAttribute("estados", Devolucion.Estado.values());
                model.addAttribute("active", "devoluciones");
                return "adminDevolucionEdit";
            }

            List<Devolucion> lista = this.devolucionService.obtenerTodasDevoluciones();
            model.addAttribute("lista", lista);
            model.addAttribute("active", "devoluciones");
            return "adminDevolucionList";
        } catch (Exception e) {
            return "redirect:/AdminDevolucionController?action=list&error=true";
        }
    }

    @PostMapping
    public String handlePost(
            @RequestParam String action,
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) Integer venta_id,
            @RequestParam(required = false) String motivo,
            @RequestParam(required = false) Devolucion.Estado estado) {
        try {
            if ("store".equals(action)) {
                boolean created = this.devolucionService.registrarDevolucion(venta_id, motivo, estado);
                if (!created) {
                    return "redirect:/AdminDevolucionController?action=create&error=venta";
                }
                return "redirect:/AdminDevolucionController?action=list&success=created";
            }

            if ("update".equals(action)) {
                boolean updated = this.devolucionService.actualizarEstadoDevolucion(id, estado);
                if (!updated) {
                    return "redirect:/AdminDevolucionController?action=list&error=true";
                }
                return "redirect:/AdminDevolucionController?action=list&success=updated";
            }

            return "redirect:/AdminDevolucionController?action=list";
        } catch (Exception e) {
            return "redirect:/AdminDevolucionController?action=create&error=true";
        }
    }
}
