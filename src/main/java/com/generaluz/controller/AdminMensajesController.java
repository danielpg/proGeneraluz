package com.generaluz.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.generaluz.entity.Mensaje;
import com.generaluz.service.MensajeService;

@Controller
@RequestMapping("/AdminMensajesController")
public class AdminMensajesController {

    private final MensajeService mensajeService;

    public AdminMensajesController(MensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }

    @GetMapping
    public String handleGet(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer id,
            Model model) {
        try {
            if ("view".equals(action)) {
                Mensaje mensaje = this.mensajeService.obtenerMensajePorId(id);
                model.addAttribute("mensaje", mensaje);
                model.addAttribute("active", "contacto");
                return "adminMensajesDetail";
            }

            if ("delete".equals(action)) {
                this.mensajeService.eliminarMensaje(id);
                return "redirect:/AdminMensajesController?action=list&success=deleted";
            }

            List<Mensaje> lista;
            if (search != null && !search.trim().isEmpty()) {
                lista = this.mensajeService.buscarMensajes(search);
                model.addAttribute("search", search);
            } else {
                lista = this.mensajeService.obtenerTodosMensajes();
            }

            model.addAttribute("lista", lista);
            model.addAttribute("active", "contacto");
            return "adminMensajesList";
        } catch (Exception e) {
            return "redirect:/AdminMensajesController?action=list&error=true";
        }
    }

    @PostMapping
    public String handlePost(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer id,
            Model model) {
        return handleGet(action, search, id, model);
    }
}
