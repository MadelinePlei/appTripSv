package com.viajes.trips.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.viajes.trips.models.Categoria;
import com.viajes.trips.models.Trip;
import com.viajes.trips.repository.TripRepository;

@Service
public class TripServiceImpl implements ITripService {

    @Autowired
    private TripRepository tripRepository;

    private List<Trip> trips;

    public TripServiceImpl() {

        trips = new ArrayList<>();

        trips.add(new Trip(
                1L,
                "Playa El Tunco",
                120.0,
                Integer.valueOf(2),
                "tunco.jpg",
                new Categoria(1, "Playa"),
                "Disfruta del surf y del ambiente relajado en El Tunco.",
                "2025-07-10",
                "Publicada",
                true
        ));

        trips.add(new Trip(
                2L,
                "Ruta de las Flores",
                200.0,
                Integer.valueOf(3),
                "flores.jpg",
                new Categoria(2, "Montaña"),
                "Recorre pueblos pintorescos y disfruta del clima fresco.",
                "2025-08-15",
                "Publicada",
                false
        ));
    }

    @Override
    public List<Trip> findAll() {
        return trips;
    }

    @Override
    public Trip findById(Long id) {

        for (Trip t : trips) {

            if (t.getId().equals(id)) {
                return t;
            }
        }

        return null;
    }

    @Override
    public void save(Trip trip) {

        if (trip.getId() == null) {

            trip.setId((long) (trips.size() + 1));

            trips.add(trip);

        } else {

            for (int i = 0; i < trips.size(); i++) {

                if (trips.get(i).getId().equals(trip.getId())) {

                    trips.set(i, trip);

                    break;
                }
            }
        }
    }

    @Override
    public void delete(Long id) {

        trips.removeIf(t -> t.getId().equals(id));
    }

    @Override
    public void guardar(Trip trip) {

        tripRepository.save(trip);
    }

    @Override
    public void eliminar(Integer idTrip) {

        tripRepository.deleteById(idTrip);
    }

    @Override
    public Trip buscarPorId(Integer idTrip) {

        return tripRepository.findById(idTrip).orElse(null);
    }
}