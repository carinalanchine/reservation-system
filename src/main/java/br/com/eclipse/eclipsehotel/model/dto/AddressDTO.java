package br.com.eclipse.eclipsehotel.model.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class AddressDTO {
  private String zipCode;
  private String addressDetails;
  private String state;
  private String neighborhood;
}
