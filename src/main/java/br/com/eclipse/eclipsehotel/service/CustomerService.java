package br.com.eclipse.eclipsehotel.service;

import br.com.eclipse.eclipsehotel.exception.NotFoundException;
import br.com.eclipse.eclipsehotel.model.Address;
import br.com.eclipse.eclipsehotel.model.Customer;
import br.com.eclipse.eclipsehotel.model.dto.AddressDTO;
import br.com.eclipse.eclipsehotel.model.dto.CustomerDTO;
import br.com.eclipse.eclipsehotel.repository.CustomerRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
  private final CustomerRepository customerRepository;
  private final AddressService addressService;

  public CustomerService(CustomerRepository customerRepository, AddressService addressService) {
    this.customerRepository = customerRepository;
    this.addressService = addressService;
  }

  public CustomerDTO create(CustomerDTO dto) {
    Address address = addressService.getAddressByZipCode(dto.getZipCode());
    Customer newCustomer = new Customer(dto.getName(), dto.getEmail(), dto.getPhone(), address);
    customerRepository.save(newCustomer);

    AddressDTO addressDTO = addressService.buildAddressDTO(newCustomer.getAddress());
    return new CustomerDTO(newCustomer.getId(),
            newCustomer.getName(),
            newCustomer.getEmail(),
            newCustomer.getPhone(),
            addressDTO
    );
  }

  protected Customer findById(String id) {
    return customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
  }

  @Cacheable("customer")
  public CustomerDTO get(String id) {
    Customer customer = findById(id);
    AddressDTO addressDTO = addressService.buildAddressDTO(customer.getAddress());
    return new CustomerDTO(customer.getId(),
            customer.getName(),
            customer.getEmail(),
            customer.getPhone(),
            addressDTO
    );
  }

  public CustomerDTO update(String customerId, CustomerDTO dto) {
    Customer customer = findById(customerId);

    customer.setEmail(dto.getEmail());
    customer.setPhone(dto.getPhone());
    customer.setName(dto.getName());
    if (!dto.getZipCode().equals(customer.getAddress().getZipCode())) {
      Address address = addressService.getAddressByZipCode(dto.getZipCode());
      customer.setAddress(address);
    }

    customerRepository.save(customer);
    AddressDTO addressDTO = addressService.buildAddressDTO(customer.getAddress());
    return new CustomerDTO(customer.getId(), customer.getName(), customer.getEmail(),
            customer.getPhone(), addressDTO);
  }

  public void delete(String customerId) {
    Customer customer = findById(customerId);
    customerRepository.delete(customer);
  }
}
