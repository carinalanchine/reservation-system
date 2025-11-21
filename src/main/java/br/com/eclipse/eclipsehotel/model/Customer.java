package br.com.eclipse.eclipsehotel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;
  @Column(nullable = false)
  private String name;
  @Email
  @Column(nullable = false)
  private String email;
  @Column(nullable = false)
  private String phone;
  @ManyToOne
  @JoinColumn(name = "address_id", nullable = false)
  private Address address;
  @Column(name = "create_at", nullable = false)
  private LocalDate createdAt;

  public Customer(String name, String email, String phone, Address address) {
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.address = address;
    this.createdAt = LocalDate.now();
  }
}
