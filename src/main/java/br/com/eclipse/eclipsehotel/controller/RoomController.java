package br.com.eclipse.eclipsehotel.controller;

import br.com.eclipse.eclipsehotel.exception.BadRequestException;
import br.com.eclipse.eclipsehotel.model.Room;
import br.com.eclipse.eclipsehotel.model.dto.JsonResponse;
import br.com.eclipse.eclipsehotel.model.dto.RoomDTO;
import br.com.eclipse.eclipsehotel.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomController {
  private final RoomService roomService;

  public RoomController(RoomService roomService) {
    this.roomService = roomService;
  }

  @PostMapping
  public ResponseEntity<JsonResponse> create(@Valid @RequestBody RoomDTO dto) {
    Room room = roomService.create(dto);
    RoomDTO responseDto = new RoomDTO(room.getId(), room.getRoomNumber(), room.getType(), room.getPrice());
    JsonResponse response = new JsonResponse(true, "Room created", responseDto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  public ResponseEntity<JsonResponse> get(@PathVariable String id) {
    if (id == null || id.isBlank()) {
      throw new BadRequestException("Room id is required");
    }

    Room room = roomService.get(id);
    RoomDTO responseDto = new RoomDTO(room.getRoomNumber(), room.getType(), room.getId(), room.getPrice());
    JsonResponse response = new JsonResponse(true, "Room found", responseDto);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<JsonResponse> update(@PathVariable String id, @Valid @RequestBody RoomDTO dto) {
    if (id == null || id.isBlank()) {
      throw new BadRequestException("Room id is required");
    }

    Room room = roomService.update(id, dto);
    RoomDTO responseDto = new RoomDTO(room.getRoomNumber(), room.getType(), room.getId(), room.getPrice());
    JsonResponse response = new JsonResponse(true, "Room updated", responseDto);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<JsonResponse> delete(@PathVariable String id) {
    if (id == null || id.isBlank()) {
      throw new BadRequestException("Room id is required");
    }

    roomService.delete(id);
    JsonResponse response = new JsonResponse(true, "Room deleted", null);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }
}
