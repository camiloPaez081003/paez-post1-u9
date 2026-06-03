package com.paez.paezpost1u9.controller;

import com.paez.paezpost1u9.model.Usuario;
import com.paez.paezpost1u9.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UsuarioService service;

    // Inyección por constructor exigida por la rúbrica de la UFPS
    public AuthController(UsuarioService service) {
        this.service = service;
    }

    // Mapea la URL de inicio de sesión
    @GetMapping("/login")
    public String mostrarLogin() {
        return "auth/login";
    }

    // Mapea la URL del formulario de registro enviando un objeto vacío para el formulario
    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "auth/registro";
    }

    // Procesa los datos del formulario de registro y valida que no tengan errores
    @PostMapping("/registro")
    public String registrar(@Valid @ModelAttribute("usuario") Usuario usuario, BindingResult result) {
        if (result.hasErrors()) {
            return "auth/registro"; // Si tiene errores de validación, se queda en el registro y los muestra
        }
        try {
            service.registrar(usuario);
            return "redirect:/login?registrado"; // Si todo sale bien, lo manda al login con un mensaje de éxito
        } catch (RuntimeException e) {
            // Si el correo ya existía en la base de datos, captura la excepción y la pinta en el input
            result.rejectValue("email", "error.email", e.getMessage());
            return "auth/registro";
        }
    }

    // Mapea el Dashboard del usuario común
    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication auth) {
        model.addAttribute("usuario", auth.getName());
        model.addAttribute("roles", auth.getAuthorities());
        return "dashboard";
    }

    // Mapea el Panel de Administración (Solo accesible por el rol ADMIN)
    @GetMapping("/admin")
    public String adminPanel(Model model) {
        model.addAttribute("usuarios", service.listarTodos());
        return "admin/panel";
    }
}