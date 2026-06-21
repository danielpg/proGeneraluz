package com.generaluz.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.generaluz.entity.Usuario;
import com.generaluz.service.UsuarioService;

@Controller
@RequestMapping("/AdminUsuariosController")
public class AdminUsuariosController {

    private final UsuarioService usuarioService;

    public AdminUsuariosController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String handleGet(
            @RequestParam(required = false) String action,
            @RequestParam(required = false) Integer id,
            Model model,
            HttpSession session) {
        try {
            if ("create".equals(action)) {
                model.addAttribute("active", "usuarios");
                return "adminUsuariosCreate";
            }

            if ("edit".equals(action)) {
                Usuario usuario = this.usuarioService.obtenerUsuarioPorId(id);
                model.addAttribute("usuario", usuario);
                model.addAttribute("active", "usuarios");
                return "adminUsuariosEdit";
            }

            if ("delete".equals(action)) {
                Usuario currentUser = (Usuario) session.getAttribute("usuario");
                if (currentUser != null && currentUser.getId() == id) {
                    return "redirect:/AdminUsuariosController?action=list&error=self_delete";
                }

                this.usuarioService.eliminarUsuario(id);
                return "redirect:/AdminUsuariosController?action=list&success=deleted";
            }

            List<Usuario> lista = this.usuarioService.obtenerTodosUsuarios();
            model.addAttribute("lista", lista);
            model.addAttribute("active", "usuarios");
            return "adminUsuariosList";
        } catch (Exception e) {
            return "redirect:/AdminUsuariosController?action=list&error=true";
        }
    }

    @PostMapping
    public String handlePost(
            @RequestParam String action,
            @RequestParam(required = false) Integer id,
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam(required = false) String password) {
        try {
            if ("store".equals(action)) {
                this.usuarioService.agregarUsuario(nombre, email, password);
                return "redirect:/AdminUsuariosController?action=list&success=created";
            }

            if ("update".equals(action)) {
                this.usuarioService.editarUsuario(id, nombre, email, password);
                return "redirect:/AdminUsuariosController?action=list&success=updated";
            }

            return "redirect:/AdminUsuariosController?action=list";
        } catch (Exception e) {
            return "redirect:/AdminUsuariosController?action=list&error=true";
        }
    }
}
