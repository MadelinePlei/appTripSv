package com.viajes.trips.controllers;

import com.viajes.trips.models.Categoria;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.List;



@Controller
public class CategoriasTripController {

    // Lista de categorías (simulando una base de datos en memoria)
    private List<Categoria> categorias = new ArrayList<>();
    private Long nextId = 1L;

    // Mostrar todas las categorías
    @GetMapping("/categoriasTrip")
    public String listCategorias(Model model) {
        model.addAttribute("categorias", categorias);
        return "categoriasTrip/listCategoria"; // apunta al HTML en templates/categoriasTrip
    }

    // Formulario para crear nueva categoría
    @GetMapping("/categoriasTrip/create")
    public String createCategoriaForm(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoriasTrip/formCategoria"; // apunta al HTML en templates/categoriasTrip
    }

    // Guardar categoría
    @PostMapping("/categoriasTrip/save")
    public String saveCategoria(@ModelAttribute Categoria categoria) {
    	categoria.setIdCategoria(nextId.intValue());
        categorias.add(categoria);
        return "redirect:/categoriasTrip"; // redirige a la lista
    }
}