package br.com.eclipse.eclipsehotel.model.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class JsonResponse {
  private boolean success;
  private String message;
  private Object data;
  private LocalDateTime timestamp;

  public JsonResponse(boolean success, String message, Object data) {
    this.success = success;
    this.message = message;
    this.data = data;
    this.timestamp = LocalDateTime.now();
  }
}
