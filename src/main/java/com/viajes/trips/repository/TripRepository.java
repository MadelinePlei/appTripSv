package com.viajes.trips.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.viajes.trips.models.Trip;

public interface TripRepository extends JpaRepository<Trip, Integer> {

}
