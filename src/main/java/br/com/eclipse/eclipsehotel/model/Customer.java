package br.com.eclipse.eclipsehotel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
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
  @Column(name = "create_at", nullable = false)
  private LocalDate createdAt;

  public Customer(String name, String email, String phone) {
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.createdAt = LocalDate.now();
  }
}
