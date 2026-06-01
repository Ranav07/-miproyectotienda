package com.tienda.miproyectotienda.controller;

import com.tienda.miproyectotienda.model.Usuario;
import com.tienda.miproyectotienda.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador que maneja el registro de usuarios en la tienda.
 */
@Controller
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // ── MOSTRAR FORMULARIO DE REGISTRO ─────────────────────────

    /**
     * Muestra el formulario de registro con un objeto Usuario vacío.
     */
    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    // ── PROCESAR REGISTRO DE USUARIO ───────────────────────────

    /**
     * Recibe los datos del formulario, los valida y guarda el usuario.
     * Si hay errores de validación, vuelve al formulario.
     * Si todo es correcto, redirige al login.
     */
    @PostMapping("/registro")
    public String registrar(
            @Valid @ModelAttribute("usuario") Usuario usuario,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        // Si las validaciones (@NotBlank, @Email, etc.) fallan,
        // se devuelve al formulario con los errores visibles
        if (result.hasErrors()) {
            return "registro";
        }

        // Guardar el usuario en la base de datos
        usuarioService.guardar(usuario);

        // Mensaje de éxito que se mostrará en la página de login
        redirectAttributes.addFlashAttribute("mensajeExito",
                "Usuario registrado correctamente. Inicia sesión.");

        return "redirect:/login";
    }

    // ── MOSTRAR FORMULARIO DE LOGIN ────────────────────────────

    /**
     * Muestra el formulario de inicio de sesión (login.html).
     * Si el usuario llega con ?error en la URL, la vista mostrará
     * un mensaje de credenciales incorrectas.
     */
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    // ── PROCESAR INICIO DE SESIÓN ──────────────────────────────

    /**
     * Recibe el correo y la contraseña del formulario de login.
     *
     * HttpSession es un objeto del servidor que permite almacenar
     * datos entre distintas peticiones de un mismo usuario (mientras
     * dure su visita). Aquí guardamos el usuario autenticado para
     * poder identificarlo en otras páginas.
     *
     * La contraseña se compara en texto plano. Esto es solo para
     * aprendizaje; en un proyecto real se debe usar un hash (bcrypt).
     */
    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam String correo,
            @RequestParam String password,
            HttpSession session) {

        // Buscar usuario por correo en la base de datos
        Usuario usuario = usuarioService.buscarPorCorreo(correo);

        // Si existe y la contraseña coincide, guardar en sesión
        if (usuario != null && usuario.getPassword().equals(password)) {
            session.setAttribute("usuario", usuario);
            return "redirect:/";
        }

        // Si las credenciales son incorrectas, redirigir con ?error
        return "redirect:/login?error";
    }

    // ── CERRAR SESIÓN ──────────────────────────────────────────

    /**
     * Invalida la sesión actual (elimina todos los datos guardados,
     * incluyendo el usuario) y redirige a la página de inicio.
     */
    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
