package br.com.eclipse.eclipsehotel.repository;

import br.com.eclipse.eclipsehotel.model.Reservation;
import br.com.eclipse.eclipsehotel.model.ReservationId;
import br.com.eclipse.eclipsehotel.model.Room;
import br.com.eclipse.eclipsehotel.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, ReservationId> {
  @Query("SELECT r.reservationId.room FROM Reservation r WHERE r.reservationId.status = :status")
  List<Room> findRoomsByStatus(@Param("status") Status status);

  @Query("SELECT r FROM Reservation r " +
          "WHERE r.reservationId.room = :room " +
          "AND r.reservationId.status IN (" +
          "    br.com.eclipse.eclipsehotel.model.Status.SCHEDULED," +
          "    br.com.eclipse.eclipsehotel.model.Status.IN_USE) " +
          "AND (r.reservationId.checkIn <= :endDate " +
          "     AND r.reservationId.checkOut >= :startDate)")
  List<Reservation> findReservationsBetweenDatesByRoom(@Param("startDate") LocalDate startDate,
                                            @Param("endDate") LocalDate endDate,
                                            @Param("room") Room room);

  @Query("SELECT r FROM Reservation r " +
          "WHERE r.reservationId.checkIn >= :startDate AND r.reservationId.checkOut <= :endDate ")
  List<Reservation> findReservationsBetweenDates(@Param("startDate") LocalDate startDate,
                                                 @Param("endDate") LocalDate endDate);

}
