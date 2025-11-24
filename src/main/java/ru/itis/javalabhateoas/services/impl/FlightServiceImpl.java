package ru.itis.javalabhateoas.services.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itis.javalabhateoas.models.Flight;
import ru.itis.javalabhateoas.repositories.FlightsRepository;
import ru.itis.javalabhateoas.services.FlightService;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class FlightServiceImpl implements FlightService {
    private final FlightsRepository flightsRepository;

    @Override
    @Transactional
    public Flight schedule(UUID flightId) {
        Flight flight = flightsRepository.findById(flightId)
                .orElseThrow(() -> new IllegalArgumentException("Flight not found: " + flightId));

        flight.schedule();

        return flightsRepository.save(flight);
    }
}
