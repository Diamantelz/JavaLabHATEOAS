package ru.itis.javalabhateoas.services;

import ru.itis.javalabhateoas.models.Flight;

import java.util.UUID;

public interface FlightService {
    Flight schedule(UUID flightId);
}
