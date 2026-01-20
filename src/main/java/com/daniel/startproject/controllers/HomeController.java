package com.daniel.startproject.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Model model){ //Estamos definiendo un punto de entrada y el end point es la raiz
        model.addAttribute("mensaje", "Bienvenidos a mi aplicacion con Spring Boot");
        return "index";//Carga la plantilla index.html desde src/main/resources/templates
    }
}
