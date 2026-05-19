package com.viajes.trips.service.db;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.viajes.trips.models.Categoria;
import com.viajes.trips.repository.CategoriaRepository;
import com.viajes.trips.service.ICategoriaService;

@Service
public class CategoriasServiceJpa implements ICategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public List<Categoria> buscarTodas() {
        return categoriaRepository.findAll();
    }

}