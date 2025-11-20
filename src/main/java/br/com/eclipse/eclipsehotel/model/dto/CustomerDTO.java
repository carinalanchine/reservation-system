package br.com.eclipse.eclipsehotel.model.dto;

import br.com.eclipse.eclipsehotel.model.Address;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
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
  private Address address;

  public CustomerDTO(String id, String name, String email, String phone, Address address) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.address = address;
  }
}
