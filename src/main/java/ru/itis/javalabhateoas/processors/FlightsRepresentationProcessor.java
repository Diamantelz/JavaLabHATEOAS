package ru.itis.javalabhateoas.processors;

import lombok.RequiredArgsConstructor;
import org.springframework.data.rest.webmvc.support.RepositoryEntityLinks;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;
import ru.itis.javalabhateoas.controllers.FlightsController;
import ru.itis.javalabhateoas.models.Flight;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
@RequiredArgsConstructor
public class FlightsRepresentationProcessor implements RepresentationModelProcessor<EntityModel<Flight>> {

    private final RepositoryEntityLinks links;

    @Override
    public EntityModel<Flight> process(EntityModel<Flight> model) {
        Flight flight = model.getContent();
        if (flight != null) {
            switch (flight.getState()) {
                case "Draft":
                    model.add(linkTo(methodOn(FlightsController.class)
                            .schedule(flight.getId()))
                            .withRel("schedule")
                            .withType("PUT"));
                    break;
                case "Scheduled":
                    model.add(links.linkToItemResource(Flight.class, flight.getId())
                            .withRel("cancel")
                            .withType("DELETE"));
                    break;
                default:
                // no actions
            }
        }
        return model;
    }
}
