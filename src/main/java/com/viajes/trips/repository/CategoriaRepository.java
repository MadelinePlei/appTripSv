package com.viajes.trips.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.viajes.trips.models.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

}