package br.com.eclipse.eclipsehotel.exception;
import lombok.Getter;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus
public class HttpErrorException extends RuntimeException {
  private final int statusCode;

  public HttpErrorException(String message, int statusCode) {
    super(message);
    this.statusCode = statusCode;
  }
}
