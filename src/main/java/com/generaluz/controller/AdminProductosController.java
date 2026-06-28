package com.generaluz.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.generaluz.entity.Producto;
import com.generaluz.service.ProductoService;

@Controller
@RequestMapping("/AdminProductosController")
public class AdminProductosController {

    private final ProductoService productoService;

    public AdminProductosController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public String handleGet(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) String search,
            Model model) {
        try {
            if ("create".equals(action)) {
                model.addAttribute("active", "productos");
                return "adminProductosCreate";
            }

            if ("edit".equals(action)) {
                Producto producto = this.productoService.obtenerProductoPorId(id);
                model.addAttribute("producto", producto);
                model.addAttribute("active", "productos");
                return "adminProductosEdit";
            }

            if ("delete".equals(action)) {
                this.productoService.eliminarProducto(id);
                return "redirect:/AdminProductosController?action=list&success=deleted";
            }

            List<Producto> lista = this.productoService.buscarProductosPorTitulo(search);
            model.addAttribute("lista", lista);
            model.addAttribute("search", search);
            model.addAttribute("active", "productos");
            return "adminProductosList";
        } catch (Exception e) {
            return "redirect:/AdminProductosController?action=list&error=true";
        }
    }

    @PostMapping
    public String handlePost(
            @RequestParam String action,
            @RequestParam(required = false) Integer id,
            @RequestParam String titulo,
            @RequestParam String descripcion,
            @RequestParam BigDecimal precio,
            @RequestParam int stock,
            @RequestParam String imagen_url,
            @RequestParam int potencia) {
        try {
            if ("store".equals(action)) {
                this.productoService.agregarProducto(titulo, descripcion, precio, stock, imagen_url, potencia);
                return "redirect:/AdminProductosController?action=list&success=created";
            }

            if ("update".equals(action)) {
                this.productoService.editarProducto(id, titulo, descripcion, precio, stock, imagen_url, potencia);
                return "redirect:/AdminProductosController?action=list&success=updated";
            }

            return "redirect:/AdminProductosController?action=list";
        } catch (Exception e) {
            return "redirect:/AdminProductosController?action=list&error=true";
        }
    }
}


