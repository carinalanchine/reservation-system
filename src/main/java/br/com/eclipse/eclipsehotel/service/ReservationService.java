package br.com.eclipse.eclipsehotel.service;

import br.com.eclipse.eclipsehotel.exception.BadRequestException;
import br.com.eclipse.eclipsehotel.exception.NotFoundException;
import br.com.eclipse.eclipsehotel.exception.RoomUnavailableException;
import br.com.eclipse.eclipsehotel.model.*;
import br.com.eclipse.eclipsehotel.model.dto.ReservationDTO;
import br.com.eclipse.eclipsehotel.repository.ReservationRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {
  private final ReservationRepository reservationRepository;
  private final CustomerService customerService;
  private final RoomService roomService;

  public ReservationService(ReservationRepository reservationRepository,
                            CustomerService customerService,
                            RoomService roomService) {
    this.reservationRepository = reservationRepository;
    this.customerService = customerService;
    this.roomService = roomService;
  }

  public Reservation open(ReservationDTO dto) {
    Customer customer = customerService.get(dto.getCustomerId());
    Room room = roomService.get(dto.getRoomId());
    LocalDate checkIn = LocalDate.parse(dto.getCheckIn());
    LocalDate checkOut = LocalDate.parse(dto.getCheckOut());

    if (checkIn.isAfter(checkOut)) {
      throw new BadRequestException("Check-out date is after check-in date");
    }
    if (!isRoomAvailable(room, checkIn, checkOut)) {
      throw new RoomUnavailableException();
    }

    Status status = checkIn.isAfter(LocalDate.now()) ? Status.SCHEDULED : Status.IN_USE;
    Reservation reservation = new Reservation(customer, room, status, checkIn, checkOut);
    return reservationRepository.save(reservation);
  }

  public Reservation close(ReservationDTO dto) {
    Reservation reservation = get(dto);
    Status status = defineFinishedReservationStatus(reservation);
    reservation.getReservationId().setStatus(status);
    return reservationRepository.save(reservation);
  }

  @Cacheable("reservations-bydate")
  public List<Reservation> getReservationsBetweenDates(LocalDate start, LocalDate end) {
    return reservationRepository.findReservationsBetweenDates(start,end);
  }

  @Cacheable("unavailable-rooms")
  public List<Room> getRoomsInUse() {
    return reservationRepository.findRoomsByStatus(Status.IN_USE);
  }

  @Cacheable("reservation")
  public Reservation get(ReservationDTO dto) {
    ReservationId id = buildReservationId(dto);
    return reservationRepository.findById(id).orElseThrow(() -> new NotFoundException("Reservation not found"));
  }

  private ReservationId buildReservationId(ReservationDTO dto) {
    Customer customer = customerService.get(dto.getCustomerId());
    Room room = roomService.get(dto.getRoomId());
    String id = dto.getId();
    Status status = Status.valueOf(dto.getStatus());
    LocalDate checkIn = LocalDate.parse(dto.getCheckIn());
    LocalDate checkOut = LocalDate.parse(dto.getCheckOut());

    return new ReservationId(customer, room, status, checkIn, checkOut, id);
  }

  private boolean isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut) {
    List<Reservation> list = reservationRepository.findReservationsBetweenDatesByRoom(checkIn,checkOut,room);
    return list.isEmpty();
  }

  private Status defineFinishedReservationStatus(Reservation reservation) {
    LocalDate today = LocalDate.now();
    LocalDate checkIn = reservation.getReservationId().getCheckIn();
    LocalDate checkOut = reservation.getReservationId().getCheckOut();

    if (today.isBefore(checkIn)) {
      return Status.CANCELLED;
    }

    if (today.isAfter(checkIn) && today.isBefore(checkOut)) {
      return Status.ABSENCE;
    }

    return Status.FINISHED;
  }
}
