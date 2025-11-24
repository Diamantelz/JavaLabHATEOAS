package ru.itis.javalabhateoas.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@Setter
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ticket")
public class Ticket extends AbstractEntity {

    private String ticketNumber;
    private Integer baggageWeight;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id")
    private Flight flight;

    public void setBaggageWeightValidated(Integer newWeight) {
        if (newWeight == null) {
            throw new IllegalArgumentException("Baggage weight must not be null");
        }
        if (newWeight < 0 || newWeight > 100) {
            throw new IllegalStateException("Baggage weight must be between 0 and 100 kg");
        }
        this.baggageWeight = newWeight;
    }
}
