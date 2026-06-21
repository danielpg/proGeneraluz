package com.generaluz.controller;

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
@RequestMapping("/LoginController")
public class LoginController {

    private final UsuarioService usuarioService;

    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String login(
            @RequestParam(required = false) String action,
            HttpSession session) {
        if ("logout".equals(action)) {
            session.invalidate();
            return "redirect:/LoginController?success=loggedout";
        }

        return "login";
    }

    @PostMapping
    public String authenticate(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {
        try {
            Usuario user = this.usuarioService.validarUsuario(email, password);

            if (user != null) {
                session.setAttribute("usuario", user);
                session.setAttribute("userName", user.getNombre());
                return "redirect:/AdminController";
            }

            model.addAttribute("error", "Email o contrasena incorrectos");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "Error en el sistema. Intente mas tarde.");
            return "login";
        }
    }
}
