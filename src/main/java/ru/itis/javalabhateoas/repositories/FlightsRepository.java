package ru.itis.javalabhateoas.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import ru.itis.javalabhateoas.models.Flight;

import java.util.List;
import java.util.UUID;

@RepositoryRestResource(collectionResourceRel = "flights", path = "flights")
public interface FlightsRepository extends JpaRepository<Flight, UUID> {

    @RestResource(path = "scheduled", rel = "scheduled")
    @Query("select f from Flight f where f.state = 'Scheduled'")
    Page<Flight> findAllScheduled(Pageable pageable);

    @RestResource(path = "byCode", rel = "code")
    List<Flight> findAllByCode(String code);
}
