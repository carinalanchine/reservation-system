package br.com.eclipse.eclipsehotel.service;

import br.com.eclipse.eclipsehotel.model.Address;
import br.com.eclipse.eclipsehotel.dto.AddressDTO;
import br.com.eclipse.eclipsehotel.dto.CustomerDTO;
import br.com.eclipse.eclipsehotel.repository.CustomerRepository;
import br.com.eclipse.eclipsehotel.model.Customer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class CostumerServiceTest {
  @Mock
  private CustomerRepository customerRepository;
  @Mock
  private AddressService addressService;
  @InjectMocks
  private CustomerService service;

  @Test
  void getTest() {
    String customerId = "123-dsds";
    Address address = new Address("asas-fdfd",
            "34343-3",
            "Lugar",
            "Estado",
            "Rua",
            "Localidade"
    );
    Customer customer = new Customer(customerId,
            "João",
            "joao@gmail.com",
            "992323",
            address,
            LocalDate.now()
    );
    AddressDTO addressDTO = new AddressDTO("asas-fdfd",
            "34343-3",
            "Lugar",
            "Estado",
            "Rua",
            "Localidade"
    );

    Mockito.when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
    Mockito.when(addressService.buildAddressDTO(address)).thenReturn(addressDTO);

    CustomerDTO dto = service.get(customerId);
    assertNotNull(dto);
    assertEquals(customerId, dto.getId());
    assertEquals(customer.getName(), dto.getName());
    assertEquals(customer.getEmail(), dto.getEmail());
    assertEquals(customer.getPhone(), dto.getPhone());
    assertEquals(addressDTO, dto.getAddress());

    Mockito.verify(customerRepository, Mockito.times(1)).findById(customerId);
    Mockito.verify(addressService, Mockito.times(1)).buildAddressDTO(address);
  }
}
