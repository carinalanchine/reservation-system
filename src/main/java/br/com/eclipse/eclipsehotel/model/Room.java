package br.com.eclipse.eclipsehotel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "rooms")
public class Room {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;
  @Column(name = "room_number", nullable = false)
  private String roomNumber;
  @Column(nullable = false)
  private String type;
  @Column(nullable = false)
  private BigDecimal price;

  public Room(String roomNumber, String type, BigDecimal price) {
    this.roomNumber = roomNumber;
    this.type = type;
    this.price = price;
  }
}
