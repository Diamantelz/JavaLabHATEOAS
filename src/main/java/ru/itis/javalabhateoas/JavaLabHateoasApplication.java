package ru.itis.javalabhateoas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.ApplicationContext;
import ru.itis.javalabhateoas.models.Flight;
import ru.itis.javalabhateoas.models.Ticket;
import ru.itis.javalabhateoas.models.User;
import ru.itis.javalabhateoas.repositories.*;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@SpringBootApplication
public class JavaLabHateoasApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(JavaLabHateoasApplication.class, args);

        FlightsRepository flightRepo = context.getBean(FlightsRepository.class);
        TicketsRepository ticketRepo = context.getBean(TicketsRepository.class);
        UsersRepository userRepo = context.getBean(UsersRepository.class);

        Random rnd = new Random();

        List<String> airports = List.of("SVO", "DME", "LED", "KZN", "AER", "OVB");

        // создадим 3 рейса со случайными маршрутами и состояниями
        List<Flight> flights = IntStream.rangeClosed(1, 3)
                .mapToObj(i -> {
                    String origin = airports.get(rnd.nextInt(airports.size()));
                    String destination;
                    do {
                        destination = airports.get(rnd.nextInt(airports.size()));
                    } while (destination.equals(origin)); // чтобы вылет и прилёт не совпадали

                    return Flight.builder()
                            .code("SU" + (100 + rnd.nextInt(900)))
                            .origin(origin)
                            .destination(destination)
                            .state(rnd.nextBoolean() ? "Draft" : "Scheduled")
                            .build();
                })
                .collect(Collectors.toList());

        flightRepo.saveAll(flights);

        // по 3 билета на каждый рейс
        List<Ticket> tickets = flights.stream()
                .flatMap(flight -> IntStream.rangeClosed(1, 3)
                        .mapToObj(i -> Ticket.builder()
                                .ticketNumber("T" + UUID.randomUUID().toString().substring(0, 8))
                                .baggageWeight(rnd.nextInt(101)) // 0–100 кг
                                .flight(flight)
                                .build())
                )
                .collect(Collectors.toList());

        ticketRepo.saveAll(tickets);

        // создадим 2 пассажиров и рандомно присвоим им рейсы
        User user1 = User.builder()
                .firstName("Passenger" + rnd.nextInt(100))
                .lastName("Test" + rnd.nextInt(100))
                .flights(flights.subList(0, rnd.nextInt(flights.size()) + 1))
                .build();

        User user2 = User.builder()
                .firstName("Passenger" + rnd.nextInt(100))
                .lastName("Test" + rnd.nextInt(100))
                .flights(flights.subList(rnd.nextInt(flights.size()), flights.size()))
                .build();

        userRepo.saveAll(List.of(user1, user2));
    }
}
