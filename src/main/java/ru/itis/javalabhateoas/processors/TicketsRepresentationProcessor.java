package ru.itis.javalabhateoas.processors;

import lombok.RequiredArgsConstructor;
import org.springframework.data.rest.webmvc.support.RepositoryEntityLinks;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;
import ru.itis.javalabhateoas.models.Ticket;

@Component
@RequiredArgsConstructor
public class TicketsRepresentationProcessor implements RepresentationModelProcessor<EntityModel<Ticket>> {

    private final RepositoryEntityLinks links;

    @Override
    public EntityModel<Ticket> process(EntityModel<Ticket> model) {
        Ticket ticket = model.getContent();
        if (ticket != null) {
            Link base = links
                    .linkForItemResource(Ticket.class, ticket.getId())
                    .withSelfRel();

            Link baggageLink = Link.of(
                    base.getHref() + "/baggage/{value}",
                    "updateBaggage"
            ).withType("PUT");

            model.add(baggageLink);
        }
        return model;
    }
}
