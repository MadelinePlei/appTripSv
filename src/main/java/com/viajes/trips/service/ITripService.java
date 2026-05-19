package com.viajes.trips.service;

import java.util.List;
import com.viajes.trips.models.Trip;


public interface ITripService {

    List<Trip> findAll();

    Trip findById(Long id);

    void save(Trip trip);
    
    void delete(Long id);
    public void guardar(Trip trip);

    public void eliminar(Integer idTrip);

    public Trip buscarPorId(Integer idTrip);

}