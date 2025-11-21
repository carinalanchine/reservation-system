package br.com.eclipse.eclipsehotel.repository;

import br.com.eclipse.eclipsehotel.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, String> {}
