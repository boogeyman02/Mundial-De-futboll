package com.mongofut.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.mongofut.app.entity.Asociacion;
import com.mongofut.app.repository.AsociacionRepository;

@Controller
public class AsociacionTemplateController {

    @Autowired
    private AsociacionRepository asociacionRepository;

    // Listar todas las asociaciones
    @GetMapping("/lista")
    public String listarAsociaciones(Model model) {
        model.addAttribute("asociaciones", asociacionRepository.findAll());
        return "listarAsociacion";
    }

    // Mostrar formulario para nueva asociación
    @GetMapping("/FormAsociacion")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("asociacion", new Asociacion());
        return "FormAsociacion";
    }

    // Mostrar formulario para editar asociación
    @GetMapping("/editarAsociacion/{id}")
    public String mostrarFormularioEditar(@PathVariable String id, Model model) {
        Asociacion asociacion = asociacionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de asociación inválido: " + id));
        model.addAttribute("asociacion", asociacion);
        return "FormAsociacion";
    }

    // Procesar guardado (para crear y actualizar)
    @PostMapping("/guardarAsociacion")
    public String guardarAsociacion(@ModelAttribute Asociacion asociacion) {
        // Si el ID está vacío, es una nueva asociación
        if(asociacion.getId() == null || asociacion.getId().isEmpty()) {
            asociacion.setId(null); // Para que MongoDB genere un nuevo ID
        }
        asociacionRepository.save(asociacion);
        return "redirect:/lista";
    }

    // Eliminar asociación
    @GetMapping("/eliminarAsociacion/{id}")
    public String eliminarAsociacion(@PathVariable String id) {
        try {
            asociacionRepository.deleteById(id);
        } catch (Exception e) {
            System.err.println("Error al eliminar asociación: " + e.getMessage());
        }
        return "redirect:/lista";
    }
}