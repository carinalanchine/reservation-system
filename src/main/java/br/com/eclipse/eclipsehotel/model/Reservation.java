package br.com.eclipse.eclipsehotel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "reservations")
public class Reservation {
  @EmbeddedId
  private ReservationId reservationId;

  public Reservation(Customer customer, Room room, Status status, LocalDateTime checkIn, LocalDateTime checkOut) {
    this.reservationId = new ReservationId(customer, room, status, checkIn, checkOut);
  }
}
