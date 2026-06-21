package com.generaluz.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PublicPageController {

    @GetMapping({"/", "/index", "/index.html"})
    public String index() {
        return "index";
    }

    @GetMapping({"/mensajes", "/mensajes.html"})
    public String mensajes() {
        return "mensajes";
    }

    @GetMapping({"/nosotros", "/nosotros.html"})
    public String nosotros() {
        return "nosotros";
    }
}
