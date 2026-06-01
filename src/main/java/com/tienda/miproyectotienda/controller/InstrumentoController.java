package com.tienda.miproyectotienda.controller;

import com.tienda.miproyectotienda.model.Instrumento;
import com.tienda.miproyectotienda.model.Categoria;
import com.tienda.miproyectotienda.service.InstrumentoService;
import com.tienda.miproyectotienda.repository.CategoriaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.*;

@Controller
public class InstrumentoController {

    @Autowired
    private InstrumentoService instrumentoService;

    @Autowired
    private CategoriaRepository categoriaRepository;

    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/";

    // ── PÁGINAS TIENDA ────────────────────────────────────────

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("instrumentos", instrumentoService.obtenerTodos());
        return "index";
    }

    @GetMapping("/guitarras")
    public String guitarras(Model model) {
        model.addAttribute("instrumentos", instrumentoService.obtenerPorCategoria(1L));
        return "guitarras";
    }

    @GetMapping("/pianos")
    public String pianos(Model model) {
        model.addAttribute("instrumentos", instrumentoService.obtenerPorCategoria(2L));
        return "pianos";
    }

    @GetMapping("/accesorios")
    public String accesorios(Model model) {
        model.addAttribute("instrumentos", instrumentoService.obtenerPorCategoria(3L));
        return "accesorios";
    }

    // ── FORMULARIO ADMIN (ver tabla + formulario) ─────────────

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("instrumento", new Instrumento());
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("instrumentos", instrumentoService.obtenerTodos());
        return "formulario";
    }

    // ── CRUD - EDITAR ─────────────────────────────────────────

    @GetMapping("/instrumentos/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Instrumento instrumento = instrumentoService.obtenerPorId(id);
        if (instrumento == null) {
            return "redirect:/formulario";
        }
        model.addAttribute("instrumento", instrumento);
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("instrumentos", instrumentoService.obtenerTodos());
        return "formulario";
    }

    // ── CRUD - GUARDAR (crear y actualizar) ───────────────────

    @PostMapping("/instrumentos/guardar")
    public String guardar(
            @Valid @ModelAttribute("instrumento") Instrumento instrumento,
            BindingResult result,
            @RequestParam(value = "archivoImagen", required = false) MultipartFile archivoImagen,
            @RequestParam(value = "categoria.id", required = false) Long categoriaId,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("categorias", categoriaRepository.findAll());
            model.addAttribute("instrumentos", instrumentoService.obtenerTodos());
            return "formulario";
        }

        // Asignar categoría
        if (categoriaId != null) {
            Categoria cat = categoriaRepository.findById(categoriaId).orElse(null);
            instrumento.setCategoria(cat);
        }

        // Manejar imagen
        if (archivoImagen != null && !archivoImagen.isEmpty()) {
            try {
                Path uploadPath = Paths.get(UPLOAD_DIR);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                String nombreArchivo = System.currentTimeMillis() + "_" + archivoImagen.getOriginalFilename();
                Path rutaDestino = uploadPath.resolve(nombreArchivo);
                Files.copy(archivoImagen.getInputStream(), rutaDestino, StandardCopyOption.REPLACE_EXISTING);
                instrumento.setImagen(nombreArchivo);
            } catch (IOException e) {
                model.addAttribute("mensajeError", "Error al subir la imagen: " + e.getMessage());
                model.addAttribute("categorias", categoriaRepository.findAll());
                model.addAttribute("instrumentos", instrumentoService.obtenerTodos());
                return "formulario";
            }
        }

        instrumentoService.guardar(instrumento);
        redirectAttributes.addFlashAttribute("mensajeExito", "Instrumento guardado correctamente.");
        return "redirect:/formulario";
    }

    // ── CRUD - ELIMINAR ───────────────────────────────────────

    @PostMapping("/instrumentos/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        instrumentoService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Instrumento eliminado correctamente.");
        return "redirect:/formulario";
    }
}