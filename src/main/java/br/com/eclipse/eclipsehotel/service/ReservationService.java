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

  protected Reservation findById(ReservationId id) {
    return reservationRepository.findById(id).orElseThrow(() -> new NotFoundException("Reservation not found"));
  }

  public ReservationDTO open(ReservationDTO dto) {
    Customer customer = customerService.findById(dto.getCustomerId());
    Room room = roomService.findById(dto.getRoomId());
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
    reservationRepository.save(reservation);
    return buildReservationDTO(reservation);
  }

  public ReservationDTO close(ReservationDTO dto) {
    Reservation reservation = findById(buildReservationId(dto));
    reservationRepository.delete(reservation);
    Status status = defineFinishedReservationStatus(reservation);
    reservation.getReservationId().setStatus(status);
    reservationRepository.save(reservation);
    return buildReservationDTO(reservation);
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
  public ReservationDTO get(ReservationDTO dto) {
    Reservation reservation = findById(buildReservationId(dto));
    return buildReservationDTO(reservation);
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

    if ((today.isEqual(checkIn) || today.isAfter(checkIn)) && today.isBefore(checkOut)) {
      return Status.ABSENCE;
    }

    return Status.FINISHED;
  }

  private ReservationDTO buildReservationDTO(Reservation reservation) {
    return new ReservationDTO(reservation.getReservationId().getId(),
            reservation.getReservationId().getCustomer().getId(),
            reservation.getReservationId().getRoom().getId(),
            reservation.getReservationId().getCheckIn().toString(),
            reservation.getReservationId().getCheckOut().toString(),
            reservation.getReservationId().getStatus().toString());
  }

    private ReservationId buildReservationId(ReservationDTO dto) {
    Customer customer = customerService.findById(dto.getCustomerId());
    Room room = roomService.findById(dto.getRoomId());
    String id = dto.getId();
    Status status = Status.valueOf(dto.getStatus());
    LocalDate checkIn = LocalDate.parse(dto.getCheckIn());
    LocalDate checkOut = LocalDate.parse(dto.getCheckOut());

    return new ReservationId(id, customer, room, checkIn, checkOut, status);
  }
}
