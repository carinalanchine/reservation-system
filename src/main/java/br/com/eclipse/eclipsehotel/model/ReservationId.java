package br.com.eclipse.eclipsehotel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class ReservationId implements Serializable {
  private String id;
  @OneToOne
  @JoinColumn(name = "customer_id")
  private Customer customer;
  @OneToOne
  @JoinColumn(name = "room_id")
  private Room room;
  @Column(name = "checkin")
  private LocalDate checkIn;
  @Column(name = "checkout")
  private LocalDate checkOut;
  private Status status;

  public ReservationId(Customer customer, Room room, Status status, LocalDate checkIn, LocalDate checkOut) {
    id = UUID.randomUUID().toString();
    this.customer = customer;
    this.room = room;
    this.status = status;
    this.checkIn = checkIn;
    this.checkOut = checkOut;
  }

  public ReservationId(Customer customer, Room room, Status status, LocalDate checkIn, LocalDate checkOut, String id) {
    this.id = id;
    this.customer = customer;
    this.room = room;
    this.status = status;
    this.checkIn = checkIn;
    this.checkOut = checkOut;
  }
}
