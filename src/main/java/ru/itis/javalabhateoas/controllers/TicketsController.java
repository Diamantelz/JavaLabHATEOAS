package ru.itis.javalabhateoas.controllers;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.rest.webmvc.RepositoryRestController;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import ru.itis.javalabhateoas.models.Ticket;
import ru.itis.javalabhateoas.services.TicketService;

import java.util.UUID;

@RepositoryRestController
@RequiredArgsConstructor
public class TicketsController {
    private final TicketService ticketsService;

    @PutMapping("/tickets/{ticket-id}/baggage/{value}")
    public @ResponseBody ResponseEntity<EntityModel<?>> updateBaggage(
            @PathVariable("ticket-id") @NotNull UUID ticketId,
            @PathVariable("value") @NotNull Integer newWeight) {

        Ticket updated = ticketsService.updateBaggage(ticketId, newWeight);
        return ResponseEntity.ok(EntityModel.of(updated));
    }
}
