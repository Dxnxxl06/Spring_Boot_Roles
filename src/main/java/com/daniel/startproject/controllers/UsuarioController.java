package com.daniel.startproject.controllers;

import java.util.List;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.daniel.startproject.domain.UsersAuth;

@RequestMapping("/usuarios")
public class UsuarioController {
    @ModelAttribute("roles")
    public List<String> roles(){
        return List.of("ADMIN", "USUARIO", "INVITADO");
    }

    @GetMapping("/form")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new UsersAuth());
        return "formulario";
    }
}
