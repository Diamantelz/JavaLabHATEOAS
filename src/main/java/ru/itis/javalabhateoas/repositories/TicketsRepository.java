package ru.itis.javalabhateoas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.itis.javalabhateoas.models.Ticket;

import java.util.UUID;

@RepositoryRestResource(collectionResourceRel = "tickets", path = "tickets")
public interface TicketsRepository extends JpaRepository<Ticket, UUID> {
}
