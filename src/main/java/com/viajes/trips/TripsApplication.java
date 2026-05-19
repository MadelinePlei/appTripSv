package com.viajes.trips;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import com.viajes.trips.repository.CategoriaRepository;

@SpringBootApplication
public class TripsApplication implements CommandLineRunner {
	 @Autowired
	    private CategoriaRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(TripsApplication.class, args);
    }
        
        @Override
        public void run(String... args) throws Exception {
        	System.out.println(repo.count());

    }
}