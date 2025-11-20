package br.com.eclipse.eclipsehotel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDateTime;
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
  private LocalDateTime checkIn;
  @Column(name = "checkout")
  private LocalDateTime checkOut;
  private Status status;

  public ReservationId(Customer customer, Room room, Status status, LocalDateTime checkIn, LocalDateTime checkOut) {
    id = UUID.randomUUID().toString();
    this.customer = customer;
    this.room = room;
    this.status = status;
    this.checkIn = checkIn;
    this.checkOut = checkOut;
  }
}
