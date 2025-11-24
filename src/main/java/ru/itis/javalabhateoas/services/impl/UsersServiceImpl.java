package ru.itis.javalabhateoas.services.impl;

import ru.itis.javalabhateoas.models.Flight;
import ru.itis.javalabhateoas.repositories.FlightsRepository;
import ru.itis.javalabhateoas.services.UsersService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itis.javalabhateoas.models.User;
import ru.itis.javalabhateoas.repositories.UsersRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService {
    private final UsersRepository usersRepository;
    private final FlightsRepository flightsRepository;

    @Override
    @Transactional
    public User bookFlight(UUID userId, UUID flightId) {
        User user = usersRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        user.getFlights().size();

        Flight flight = flightsRepository.findById(flightId)
                .orElseThrow(() -> new IllegalArgumentException("Flight not found: " + flightId));

        if (user.getFlights().contains(flight)) {
            throw new IllegalStateException("User already booked on flight: " + flightId);
        }

        user.getFlights().add(flight);
        User saved = usersRepository.save(user);
        saved.getFlights().size();

        return saved;
    }

    @Override
    @Transactional
    public User cancelFlight(UUID userId, UUID flightId) {
        User user = usersRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        user.getFlights().size();

        Flight flight = flightsRepository.findById(flightId)
                .orElseThrow(() -> new IllegalArgumentException("Flight not found: " + flightId));

        if (!user.getFlights().contains(flight)) {
            throw new IllegalStateException("User is not booked on flight: " + flightId);
        }

        user.getFlights().remove(flight);
        User saved = usersRepository.save(user);
        saved.getFlights().size();

        return saved;
    }
}
