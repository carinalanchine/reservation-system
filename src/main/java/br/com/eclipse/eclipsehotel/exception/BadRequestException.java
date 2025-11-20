package br.com.eclipse.eclipsehotel.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus
public class BadRequestException extends HttpErrorException {
  public BadRequestException(String message) {
    super(message, 400);
  }
}
