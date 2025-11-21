package br.com.eclipse.eclipsehotel.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CustomerDTO {
  private String id;
  @NotBlank
  private String name;
  @NotBlank
  private String email;
  @NotBlank
  private String phone;
  @NotBlank
  private String zipCode;
  private AddressDTO address;

  public CustomerDTO(String id, String name, String email, String phone, AddressDTO address) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.address = address;
  }

  public CustomerDTO(String id, String name, String email, String phone, String zipCode) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.zipCode = zipCode;
  }

  public CustomerDTO(String name, String email, String phone, String zipCode) {
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.zipCode = zipCode;
  }
}
