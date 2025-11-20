package br.com.eclipse.eclipsehotel.repository;

import br.com.eclipse.eclipsehotel.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, String> {}
