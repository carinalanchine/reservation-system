package br.com.eclipse.eclipsehotel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "addresses")
public class Address {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;
  @Column(name = "zip_code", nullable = false)
  private String zipCode;
  @Column(name = "address_details", nullable = false)
  private String addressDetails;
  @Column(nullable = false)
  private String state;
  @Column(nullable = false)
  private String neighborhood;

  public Address(String zipCode, String addressDetails, String state, String neighborhood) {
    this.zipCode = zipCode;
    this.addressDetails = addressDetails;
    this.state = state;
    this.neighborhood = neighborhood;
  }
}
