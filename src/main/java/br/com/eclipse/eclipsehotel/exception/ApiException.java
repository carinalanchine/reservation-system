package br.com.eclipse.eclipsehotel.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus
public class ApiException extends HttpErrorException {
  public ApiException(String message) {
    super(message, 500);
  }
}
