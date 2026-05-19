package com.viajes.trips.controllers;

import com.viajes.trips.models.Viaje;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ViajeController {

    @GetMapping("/viajes")
    public List<Viaje> obtenerViajes() {
        List<Viaje> viajes = new ArrayList<>();
        viajes.add(new Viaje("París", 1200.50, 7));
        viajes.add(new Viaje("Roma", 950.00, 5));
        viajes.add(new Viaje("Londres", 1100.75, 6));
        return viajes;
    } // cierre del método
} // cierre de la clase
