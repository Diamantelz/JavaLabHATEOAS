package ru.itis.javalabhateoas.services;

import ru.itis.javalabhateoas.models.User;

import java.util.UUID;

public interface UsersService {
    User bookFlight(UUID userId, UUID flightId);
    User cancelFlight(UUID userId, UUID flightId);
}
