package br.com.eclipse.eclipsehotel.service;

import br.com.eclipse.eclipsehotel.exception.NotFoundException;
import br.com.eclipse.eclipsehotel.model.Room;
import br.com.eclipse.eclipsehotel.model.dto.RoomDTO;
import br.com.eclipse.eclipsehotel.repository.RoomRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class RoomService {
  private final RoomRepository roomRepository;

  public RoomService(RoomRepository roomRepository) {
    this.roomRepository = roomRepository;
  }

  public RoomDTO create(RoomDTO dto) {
    Room newRoom = new Room(dto.getRoomNumber(), dto.getType(), dto.getPrice());
    roomRepository.save(newRoom);
    return new RoomDTO(newRoom.getId(), newRoom.getRoomNumber(), newRoom.getType(), newRoom.getPrice());
  }

  protected Room findById(String id) {
    return roomRepository.findById(id).orElseThrow(() -> new NotFoundException("Room not found"));
  }

  @Cacheable("room")
  public RoomDTO get(String id) {
    Room room = findById(id);
    return new RoomDTO(room.getId(), room.getRoomNumber(), room.getType(), room.getPrice());
  }

  public RoomDTO update(String roomId, RoomDTO dto) {
    Room room = findById(roomId);

    room.setRoomNumber(dto.getRoomNumber());
    room.setType(dto.getType());
    room.setPrice(dto.getPrice());
    roomRepository.save(room);
    return new RoomDTO(room.getId(), room.getRoomNumber(), room.getType(), room.getPrice());
  }

  public void delete(String roomId) {
    Room room = findById(roomId);
    roomRepository.delete(room);
  }
}
