package com.generaluz.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.generaluz.entity.EstadoVenta;
import com.generaluz.entity.Venta;
import com.generaluz.service.EstadoVentaService;
import com.generaluz.service.VentaService;

@Controller
@RequestMapping("/AdminVentasController")
public class AdminVentasController {

    private final VentaService ventaService;
    private final EstadoVentaService estadoVentaService;

    public AdminVentasController(VentaService ventaService, EstadoVentaService estadoVentaService) {
        this.ventaService = ventaService;
        this.estadoVentaService = estadoVentaService;
    }

    @GetMapping
    public String handleGet(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) Integer estadoId,
            Model model) {
        try {
            if ("edit".equals(action)) {
                Venta venta = this.ventaService.obtenerVentaPorId(id);
                List<EstadoVenta> estados = this.estadoVentaService.obtenerTodosEstados();

                model.addAttribute("venta", venta);
                model.addAttribute("estados", estados);
                model.addAttribute("active", "ventas");
                return "adminVentasEdit";
            }

            List<Venta> lista = this.ventaService.obtenerVentasFiltradas(estadoId);
            List<EstadoVenta> estados = this.estadoVentaService.obtenerTodosEstados();

            model.addAttribute("lista", lista);
            model.addAttribute("estados", estados);
            model.addAttribute("selectedEstadoId", estadoId);
            model.addAttribute("active", "ventas");
            return "adminVentasList";
        } catch (Exception e) {
            return "redirect:/AdminVentasController?action=list&error=true";
        }
    }

    @PostMapping
    public String handlePost(
            @RequestParam String action,
            @RequestParam Integer id,
            @RequestParam Integer estado_venta_id) {
        try {
            if ("update".equals(action)) {
                this.ventaService.actualizarEstadoVenta(id, estado_venta_id);
                return "redirect:/AdminVentasController?action=list&success=updated";
            }

            return "redirect:/AdminVentasController?action=list";
        } catch (Exception e) {
            return "redirect:/AdminVentasController?action=list&error=true";
        }
    }
}
