package br.com.eclipse.eclipsehotel.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AddressDTO {
  private String id;
  private String zipCode;
  private String addressDetails;
  private String state;
  private String street;
  private String neighborhood;
}
