package ru.itis.javalabhateoas.controllers;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.rest.webmvc.RepositoryRestController;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import ru.itis.javalabhateoas.services.FlightService;

import java.util.UUID;

@RepositoryRestController
@RequiredArgsConstructor
public class FlightsController {
    private final FlightService flightsService;

    @PutMapping("/flights/{flight-id}/schedule")
    public @ResponseBody ResponseEntity<EntityModel<?>> schedule(
            @PathVariable("flight-id") @NotNull UUID flightId) {

        return ResponseEntity.ok(
                EntityModel.of(flightsService.schedule(flightId))
        );
    }
}
