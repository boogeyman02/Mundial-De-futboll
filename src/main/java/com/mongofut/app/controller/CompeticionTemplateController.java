package com.mongofut.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.mongofut.app.entity.Competicion;
import com.mongofut.app.repository.CompeticionRepository;

@Controller
public class CompeticionTemplateController {

	@Autowired
    private CompeticionRepository competicionRepository;

	@GetMapping("/VerCompeticion")
	public String verCompeticiones(Model model) {
	    model.addAttribute("competiciones", competicionRepository.findAll());
	    return "listarCompeticiones"; // Asegúrate de que este HTML existe en "templates/"
	}


    @GetMapping("/competiciones/nuevo")
    public String mostrarFormularioCompeticion(Model model) {
        model.addAttribute("competicion", new Competicion());
        return "formCompeticion"; // Asegúrate de que este sea el nombre exacto de tu template HTML
    }

    @PostMapping("/competiciones/guardar")
    public String guardarCompeticion(@ModelAttribute("competicion") Competicion competicion) {
    	// Si el ID está vacío, es una nueva asociación
        if(competicion.getId() == null || competicion.getId().isEmpty()) {
        	competicion.setId(null); // Para que MongoDB genere un nuevo ID
        }
        competicionRepository.save(competicion);
        return "redirect:/VerCompeticion";
    }

    @GetMapping("/competiciones/editar/{id}")
    public String editarCompeticion(@PathVariable String id, Model model) {
        Competicion competicion = competicionRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Competición no encontrada con id: " + id));
        model.addAttribute("competicion", competicion);
        return "formCompeticion";
    }

    @GetMapping("/competiciones/eliminar/{id}")
    public String eliminarCompeticion(@PathVariable String id) {
    	try {
        competicionRepository.deleteById(id);
    	  } catch (Exception e) {
              System.err.println("Error al eliminar competicion: " + e.getMessage());
              // Podrías agregar un mensaje flash para mostrar el error al usuario
          }
        return "redirect:/VerCompeticion"; // 
    }
}