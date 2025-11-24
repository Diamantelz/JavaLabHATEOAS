package ru.itis.javalabhateoas.services.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itis.javalabhateoas.models.Ticket;
import ru.itis.javalabhateoas.repositories.TicketsRepository;
import ru.itis.javalabhateoas.services.TicketService;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class TicketServiceImpl implements TicketService {
    private final TicketsRepository ticketsRepository;

    @Override
    @Transactional
    public Ticket updateBaggage(UUID ticketId, Integer newWeight) {
        Ticket ticket = ticketsRepository.findById(ticketId)
                .orElseThrow(() -> new IllegalArgumentException("Ticket not found: " + ticketId));
        ticket.setBaggageWeightValidated(newWeight);
        return ticketsRepository.save(ticket);
    }
}
