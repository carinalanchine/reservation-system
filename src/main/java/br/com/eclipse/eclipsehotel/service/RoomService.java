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

  public Room create(RoomDTO dto) {
    Room newRoom = new Room(dto.getRoomNumber(), dto.getType(), dto.getPrice());
    roomRepository.save(newRoom);
    return newRoom;
  }

  @Cacheable("room")
  public Room get(String id) {
    return roomRepository.findById(id).orElseThrow(() -> new NotFoundException("Room not found"));
  }

  public Room update(String roomId, RoomDTO dto) {
    Room room = get(roomId);

    room.setRoomNumber(dto.getRoomNumber());
    room.setType(dto.getType());
    room.setPrice(dto.getPrice());
    return roomRepository.save(room);
  }

  public void delete(String roomId) {
    Room room = get(roomId);
    roomRepository.delete(room);
  }
}
