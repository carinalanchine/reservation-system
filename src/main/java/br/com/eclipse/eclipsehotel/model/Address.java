package br.com.eclipse.eclipsehotel.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "addresses")
public class Address {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;
  @Column(name = "zip_code")
  private String zipCode;
  @Column(name = "address_details")
  private String addressDetails;
  private String state;
  private String street;
  private String neighborhood;

  public Address(String zipCode, String addressDetails, String state, String neighborhood) {
    this.zipCode = zipCode;
    this.addressDetails = addressDetails;
    this.state = state;
    this.neighborhood = neighborhood;
  }
}
