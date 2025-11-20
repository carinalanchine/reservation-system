package br.com.eclipse.eclipsehotel.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReservationDTO {
  String id;
  @NotBlank
  String customerId;
  @NotBlank
  String roomId;
  @NotBlank
  String checkIn;
  @NotBlank
  String checkOut;
  @NotBlank
  String status;
}
