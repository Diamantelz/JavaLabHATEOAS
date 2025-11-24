package ru.itis.javalabhateoas.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@SuperBuilder
@Getter
@Setter
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "flight")
public class Flight extends AbstractEntity {

    private String code;
    private String origin;
    private String destination;

    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ticket> tickets;

    @ManyToMany(mappedBy = "flights")
    private List<User> passengers;

    private String state;

    public void schedule() {
        if ("Draft".equals(this.state)) {
            this.state = "Scheduled";
        } else if ("Cancelled".equals(this.state)) {
            throw new IllegalStateException("Cannot schedule cancelled flight");
        }
    }
}