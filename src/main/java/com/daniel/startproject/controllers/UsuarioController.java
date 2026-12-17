package com.daniel.startproject.controllers;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.daniel.startproject.domain.UsersAuth;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    /** Almacenamiento en memoria: se pierde al reiniciar. */
    private final List<UsersAuth> usuarios = new CopyOnWriteArrayList<>();

    @ModelAttribute("roles")
    public List<String> roles() {
        return List.of("ADMIN", "USUARIO", "INVITADO");
    }

    @GetMapping("/form")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new UsersAuth());
        return "formulario";
    }

    @PostMapping
    public String registrar(@ModelAttribute("usuario") UsersAuth usuario) {
        // La contraseña se descarta: este ejercicio no la guarda ni la muestra.
        usuario.setPassword(null);
        usuarios.add(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarios);
        return "usuarios";
    }
}
