package com.viajes.trips.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.viajes.trips.models.Categoria;
import com.viajes.trips.models.Trip;
import com.viajes.trips.service.ITripService;

@Controller
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private ITripService serviceTrips;

    // ===============================
    // LISTAR TODOS LOS VIAJES
    // ===============================
    @GetMapping("/list")
    public String listar(Model model) {

        model.addAttribute("viajes", serviceTrips.findAll());

        return "tabla";
    }

    // ===============================
    // VER DETALLE POR ID
    // ===============================
    @GetMapping("/view/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {

        model.addAttribute("trip", serviceTrips.findById(id));

        return "detalle";
    }

    // ===============================
    // ABRIR FORMULARIO NUEVO VIAJE
    // ===============================
    @GetMapping("/new")
    public String mostrarFormulario(Model model) {

        model.addAttribute("trip", new Trip());

        model.addAttribute("categorias", List.of(
                new Categoria(1, "Montaña"),
                new Categoria(2, "Playa"),
                new Categoria(3, "Ciudad"),
                new Categoria(4, "Aventura")
        ));

        return "form";
    }

    // ===============================
    // GUARDAR VIAJE
    // ===============================
    @PostMapping("/save")
    public String guardar(Trip trip, RedirectAttributes flash) {

        serviceTrips.save(trip);

        flash.addFlashAttribute("msg", "Viaje guardado correctamente");

        return "redirect:/trips/list";
    }

    // ===============================
    // EDITAR VIAJE
    // ===============================
    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Trip trip = serviceTrips.findById(id);

        if (trip == null) {
            return "redirect:/trips/list";
        }

        model.addAttribute("trip", trip);

        model.addAttribute("categorias", List.of(
                new Categoria(1, "Montaña"),
                new Categoria(2, "Playa"),
                new Categoria(3, "Ciudad"),
                new Categoria(4, "Aventura")
        ));

        return "form";
    }

    // ===============================
    // ELIMINAR VIAJE
    // ===============================
    @GetMapping("/delete/{id}")
    public String eliminarViaje(@PathVariable Long id) {

        serviceTrips.delete(id);

        return "redirect:/trips/list";
    }

    // ===============================
    // INIT BINDER
    // ===============================
    @InitBinder
    public void initBinder(WebDataBinder binder) {

        binder.registerCustomEditor(Categoria.class, new java.beans.PropertyEditorSupport() {

            @Override
            public void setAsText(String text) {

                Categoria c = new Categoria();

                c.setIdCategoria(Integer.valueOf(text));

                setValue(c);
            }
        });
    }
}