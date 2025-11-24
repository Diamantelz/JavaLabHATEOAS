package ru.itis.javalabhateoas.controllers;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.rest.webmvc.RepositoryRestController;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import ru.itis.javalabhateoas.models.User;
import ru.itis.javalabhateoas.services.UsersService;

import java.util.UUID;

@RepositoryRestController
@RequiredArgsConstructor
public class UsersController {

    private final UsersService usersService;

    @PutMapping("/users/{userId}/book/{flightId}")
    public @ResponseBody ResponseEntity<EntityModel<User>> bookFlight(
            @PathVariable("userId") @NotNull UUID userId,
            @PathVariable("flightId") @NotNull UUID flightId) {

        User updated = usersService.bookFlight(userId, flightId);
        return ResponseEntity.ok(EntityModel.of(updated));
    }

    @DeleteMapping("/users/{userId}/flights/{flightId}")
    public @ResponseBody ResponseEntity<EntityModel<User>> cancelFlight(
            @PathVariable("userId") @NotNull UUID userId,
            @PathVariable("flightId") @NotNull UUID flightId) {

        User updated = usersService.cancelFlight(userId, flightId);
        return ResponseEntity.ok(EntityModel.of(updated));
    }
}
