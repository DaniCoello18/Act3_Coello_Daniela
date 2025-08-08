package com.tu_paquete.gestionpublicaciones.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index"; // Spring buscará en resources/templates/index.html
    }
}
