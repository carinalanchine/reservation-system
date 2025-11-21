package br.com.eclipse.eclipsehotel.controller;

import br.com.eclipse.eclipsehotel.exception.BadRequestException;
import br.com.eclipse.eclipsehotel.model.Reservation;
import br.com.eclipse.eclipsehotel.model.Room;
import br.com.eclipse.eclipsehotel.model.dto.JsonResponse;
import br.com.eclipse.eclipsehotel.model.dto.ReservationDTO;
import br.com.eclipse.eclipsehotel.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
  private final ReservationService reservationService;

  public ReservationController(ReservationService reservationService) {
    this.reservationService = reservationService;
  }

  @PostMapping
  public ResponseEntity<JsonResponse> openReservation(@Valid @RequestBody ReservationDTO reservationDTO) {
    ReservationDTO reservationDto = reservationService.open(reservationDTO);
    JsonResponse response = new JsonResponse(true,"Reservation opened", reservationDto);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @PutMapping("/close")
  public ResponseEntity<JsonResponse> closeReservation(@Valid @RequestBody ReservationDTO dto) {
    if ((dto.getId() == null || dto.getId().isEmpty()) || (dto.getStatus() == null || dto.getStatus().isEmpty())) {
      throw new BadRequestException("Reservation id is required");
    }

    ReservationDTO reservationDto = reservationService.close(dto);
    JsonResponse response = new JsonResponse(true, "Reservation closed", reservationDto);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @GetMapping("/unavailable-rooms")
  public ResponseEntity<JsonResponse> getUnavailableRooms() {
    List<Room> list = reservationService.getRoomsInUse();
    String message = list.isEmpty() ? "No rooms found" : "Rooms found";
    JsonResponse response = new JsonResponse(true, message, list);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @GetMapping("/by-date")
  public ResponseEntity<JsonResponse> getUReservationsByDate(@RequestParam String startDate,
                                                             @RequestParam String endDate) {
    if ((startDate == null || startDate.isEmpty()) || (endDate == null || endDate.isEmpty())) {
      throw new BadRequestException("Start date and end date are required");
    }

    LocalDate start = LocalDate.parse(startDate);
    LocalDate end = LocalDate.parse(endDate);
    List<Reservation> list = reservationService.getReservationsBetweenDates(start,end);
    String message = list.isEmpty() ? "No reservations found" : "Reservations found";
    JsonResponse response = new JsonResponse(true, message, list);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }
}
