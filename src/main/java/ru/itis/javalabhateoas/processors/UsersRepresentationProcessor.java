package ru.itis.javalabhateoas.processors;

import lombok.RequiredArgsConstructor;
import org.springframework.data.rest.webmvc.support.RepositoryEntityLinks;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;
import ru.itis.javalabhateoas.models.Flight;
import ru.itis.javalabhateoas.models.User;

@Component
@RequiredArgsConstructor
public class UsersRepresentationProcessor implements RepresentationModelProcessor<EntityModel<User>> {

    private final RepositoryEntityLinks links;

    @Override
    public EntityModel<User> process(EntityModel<User> model) {
        User user = model.getContent();
        if (user != null) {
            Link base = links
                    .linkForItemResource(User.class, user.getId())
                    .withSelfRel();

            Link bookLink = Link.of(
                    base.getHref() + "/book/{flightId}",
                    "bookFlight"
            ).withType("PUT");
            model.add(bookLink);

            if (user.getFlights() != null) {
                for (Flight f : user.getFlights()) {
                    Link cancelLink = Link.of(
                            base.getHref() + "/flights/" + f.getId(),
                            "cancelFlight"
                    ).withType("DELETE");
                    model.add(cancelLink);
                }
            }
        }
        return model;
    }
}
