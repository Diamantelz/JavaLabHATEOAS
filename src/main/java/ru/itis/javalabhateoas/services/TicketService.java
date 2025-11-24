package ru.itis.javalabhateoas.services;

import ru.itis.javalabhateoas.models.Ticket;

import java.util.UUID;

public interface TicketService {
    Ticket updateBaggage(UUID ticketId, Integer newWeight);
}
