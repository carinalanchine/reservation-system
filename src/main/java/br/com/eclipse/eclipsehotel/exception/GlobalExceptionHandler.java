package br.com.eclipse.eclipsehotel.exception;

import br.com.eclipse.eclipsehotel.model.dto.JsonResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@ResponseBody
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public Map<String, Object> handleValidationExceptions() {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("message", "One or more fields are invalid");
    response.put("timestamp", LocalDateTime.now());
    return response;
  }

  @ExceptionHandler(HttpErrorException.class)
  public ResponseEntity<Object> handleHttpErrorException(HttpErrorException ex) {
    JsonResponse response = new JsonResponse(false, ex.getMessage(), null);
    return ResponseEntity.status(ex.getStatusCode()).body(response);
  }

//  @ExceptionHandler(Exception.class)
//  public ResponseEntity<Object> handleException(Exception ex) {
//    JsonResponse response = new JsonResponse(false, ex.getMessage(), null);
//    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//  }
}
