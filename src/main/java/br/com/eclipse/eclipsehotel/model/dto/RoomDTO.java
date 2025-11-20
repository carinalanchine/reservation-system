package br.com.eclipse.eclipsehotel.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
public class RoomDTO {
  private String id;
  @NotBlank
  private String roomNumber;
  @NotBlank
  private String type;
  @NotNull
  @Positive
  private BigDecimal price;
}
