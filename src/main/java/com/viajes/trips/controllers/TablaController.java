package com.viajes.trips.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.viajes.trips.models.Viaje;

@Controller
public class TablaController {

    @GetMapping("/tabla")
    public String mostrarTabla(Model model) {

        List<Viaje> viajes = new ArrayList<>();

        viajes.add(new Viaje("Cancún", 1200, 5));
        viajes.add(new Viaje("París", 2500, 7));
        viajes.add(new Viaje("Roma", 2000, 6));

        model.addAttribute("viajes", viajes);

        return "tabla";
    }
}