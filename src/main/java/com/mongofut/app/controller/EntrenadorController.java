package com.mongofut.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.mongofut.app.entity.Asociacion;
import com.mongofut.app.entity.Entrenador;
import com.mongofut.app.repository.EntrenadorRepository;

@Controller
public class EntrenadorController {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    // Listar todos los entrenadores
    @GetMapping("/VerEntrenador")
    public String listarEntrenadores(Model model) {
        model.addAttribute("entrenadores", entrenadorRepository.findAll());
        return "Verentrenador";
    }

 // Mostrar formulario para nueva asociación
    @GetMapping("/formentrenador")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        return "FormEntrenadores";
    }


    // Mostrar formulario de edición
    @GetMapping("/editarentrenador/{id}")
    public String mostrarFormularioEditar(@PathVariable String id, Model model) {
        Entrenador entrenador = entrenadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de entrenador inválido: " + id));
        model.addAttribute("entrenador", entrenador);
        return "FormEntrenadores"; // Asegúrate que coincida con tu archivo HTML
    }
    // Procesar guardado (para crear y actualizar)
    @PostMapping("/guardarEntrenador")
    public String guardarEntrenador(@ModelAttribute Entrenador entrenador) {
        // Si el ID está vacío, es una nueva asociación
        if(entrenador.getId() == null || entrenador.getId().isEmpty()) {
        	entrenador.setId(null); // Para que MongoDB genere un nuevo ID
        }
        entrenadorRepository.save(entrenador);
        return "redirect:/VerEntrenador";
    }

    // Eliminar entrenador
    @GetMapping("/eliminarEntrenador/{id}")
    public String eliminarEntrenador(@PathVariable String id) {
        try {
            entrenadorRepository.deleteById(id);
        } catch (Exception e) {
            System.err.println("Error al eliminar entrenador: " + e.getMessage());
            // Podrías agregar un mensaje flash para mostrar el error al usuario
        }
        return "redirect:/VerEntrenador"; // Redirecciona a la vista que muestra la lista
    }}