package com.mongofut.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.mongofut.app.entity.Jugador;
import com.mongofut.app.entity.Club;
import com.mongofut.app.repository.JugadorRepository;
import com.mongofut.app.repository.ClubRepository;

@Controller
public class JugadorTemplateController {

    @Autowired
    private JugadorRepository jugadorRepository;

    @Autowired
    private ClubRepository clubRepository;

    // Listar todos los jugadores
    @GetMapping("/jugadores/lista")
    public String listarJugadores(Model model) {
        model.addAttribute("jugadores", jugadorRepository.findAll());
        return "listarJugadores";
    }

    // Mostrar formulario para nuevo jugador
    @GetMapping("/jugadores/form")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("jugador", new Jugador());
        cargarListaClubes(model);
        return "formJugador";
    }

    // Mostrar formulario para editar jugador
    @GetMapping("/jugadores/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable String id, Model model) {
        Jugador jugador = jugadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de jugador inválido: " + id));
        model.addAttribute("jugador", jugador);
        cargarListaClubes(model);
        return "formJugador";
    }

    @PostMapping("/jugadores/guardar")
    public String guardarJugador(@ModelAttribute Jugador jugador) {
        Jugador jugadorToSave;

        // Si el ID está vacío, es un nuevo jugador
        if (jugador.getId() == null || jugador.getId().isEmpty()) {
            jugador.setId(null); // Para que MongoDB genere un nuevo ID
            jugadorToSave = jugador;
        } else {
            // Cargar el jugador existente para edición
            jugadorToSave = jugadorRepository.findById(jugador.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Jugador no encontrado"));
            // Actualizar los campos del jugador existente con los valores del formulario
            jugadorToSave.setNombre(jugador.getNombre());
            jugadorToSave.setApellido(jugador.getApellido());
            jugadorToSave.setNumero(jugador.getNumero());
            jugadorToSave.setPosicion(jugador.getPosicion());
        }

        // Vincular club
        if (jugador.getClub() != null && jugador.getClub().getId() != null && !jugador.getClub().getId().isEmpty()) {
            Club club = clubRepository.findById(jugador.getClub().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Club no encontrado: " + jugador.getClub().getId()));
            jugadorToSave.setClub(club);
        } else {
            jugadorToSave.setClub(null); // Permitir que no tenga club
        }

        jugadorRepository.save(jugadorToSave);
        return "redirect:/jugadores/lista";
    }

    // Eliminar jugador
    @GetMapping("/jugadores/eliminar/{id}")
    public String eliminarJugador(@PathVariable String id) {
        try {
            jugadorRepository.deleteById(id);
        } catch (Exception e) {
            System.err.println("Error al eliminar jugador: " + e.getMessage());
        }
        return "redirect:/jugadores/lista";
    }

    private void cargarListaClubes(Model model) {
        model.addAttribute("listaClubes", clubRepository.findAll());
    }
}