package br.com.eclipse.eclipsehotel.model.dto;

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
}
