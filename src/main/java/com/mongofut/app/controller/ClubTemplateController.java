package com.mongofut.app.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.mongofut.app.entity.Club;
import com.mongofut.app.entity.Entrenador;
import com.mongofut.app.entity.Asociacion;
import com.mongofut.app.entity.Competicion;
import com.mongofut.app.repository.ClubRepository;
import com.mongofut.app.repository.EntrenadorRepository;
import com.mongofut.app.repository.AsociacionRepository;
import com.mongofut.app.repository.CompeticionRepository;

@Controller
public class ClubTemplateController {

    @Autowired
    private ClubRepository clubRepository;

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Autowired
    private AsociacionRepository asociacionRepository;

    @Autowired
    private CompeticionRepository competicionRepository;

    @GetMapping("/clubslista")
    public String listarClubes(Model model) {
        model.addAttribute("clubes", clubRepository.findAll());
        return "listarClubes";
    }

    @GetMapping("/clubs/form")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("club", new Club());
        cargarListas(model);
        return "formClub";
    }

    @GetMapping("/clubs/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable String id, Model model) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de club inválido: " + id));
        model.addAttribute("club", club);
        cargarListas(model);
        return "formClub";
    }

    @PostMapping("/clubs/guardar")
    public String guardarClub(@ModelAttribute Club club) {
    	System.out.println("Nombre recibido: " + club.getNombre());
        System.out.println("Entrenador recibido: " + (club.getEntrenador() != null ? club.getEntrenador().getId() : "null"));
        System.out.println("Asociación recibida: " + (club.getAsociacion() != null ? club.getAsociacion().getId() : "null"));
        System.out.println("Competiciones recibidas: " + (club.getCompeticiones() != null ? club.getCompeticiones().size() : "null"));

        Club clubToSave;

        // Si el ID está vacío, es un nuevo club
        if (club.getId() == null || club.getId().isEmpty()) {
            club.setId(null);
            clubToSave = club;
        } else {
            // Cargar el club existente para edición
            clubToSave = clubRepository.findById(club.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Club no encontrado"));
            clubToSave.setNombre(club.getNombre());
        }

        // Vincular entrenador
        if (club.getEntrenador() != null && club.getEntrenador().getId() != null && !club.getEntrenador().getId().isEmpty()) {
            Entrenador entrenador = entrenadorRepository.findById(club.getEntrenador().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Entrenador no encontrado"));
            clubToSave.setEntrenador(entrenador);
            System.out.println("Entrenador asignado: " + entrenador.getNombre());
        } else {
            clubToSave.setEntrenador(null);
            System.out.println("Entrenador no asignado");
        }

        // Vincular asociación
        if (club.getAsociacion() != null && club.getAsociacion().getId() != null && !club.getAsociacion().getId().isEmpty()) {
            Asociacion asociacion = asociacionRepository.findById(club.getAsociacion().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Asociación no encontrada"));
            clubToSave.setAsociacion(asociacion);
            System.out.println("Asociación asignada: " + asociacion.getNombre());
        } else {
            clubToSave.setAsociacion(null);
            System.out.println("Asociación no asignada");
        }

        // Vincular competiciones
        if (club.getCompeticiones() != null && !club.getCompeticiones().isEmpty()) {
            List<Competicion> competiciones = club.getCompeticiones().stream()
                    .filter(comp -> comp.getId() != null && !comp.getId().isEmpty())
                    .map(comp -> competicionRepository.findById(comp.getId())
                            .orElseThrow(() -> new IllegalArgumentException("Competición no encontrada")))
                    .collect(Collectors.toList());
            clubToSave.setCompeticiones(competiciones);
            System.out.println("Competiciones asignadas: " + competiciones.size());
        } else {
            clubToSave.setCompeticiones(null);
            System.out.println("Competiciones no asignadas");
        }

        // Guardar y depurar
        clubRepository.save(clubToSave);
        System.out.println("Club guardado con ID: " + clubToSave.getId());
        return "redirect:/clubslista";
    }

    @GetMapping("/clubs/eliminar/{id}")
    public String eliminarClub(@PathVariable String id) {
        try {
            clubRepository.deleteById(id);
        } catch (Exception e) {
            System.err.println("Error al eliminar club: " + e.getMessage());
        }
        return "redirect:/clubslista";
    }

    private void cargarListas(Model model) {
        model.addAttribute("listaEntrenador", entrenadorRepository.findAll());
        model.addAttribute("listaAsociacion", asociacionRepository.findAll());
        model.addAttribute("listaCompeticion", competicionRepository.findAll());
    }
}