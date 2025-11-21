package br.com.eclipse.eclipsehotel.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus
public class RoomUnavailableException extends HttpErrorException {
  public RoomUnavailableException() {
    super("Room unavailable on requested period", 409);
  }
}
