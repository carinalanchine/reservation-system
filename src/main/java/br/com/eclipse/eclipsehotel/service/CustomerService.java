package br.com.eclipse.eclipsehotel.service;

import br.com.eclipse.eclipsehotel.exception.NotFoundException;
import br.com.eclipse.eclipsehotel.model.Customer;
import br.com.eclipse.eclipsehotel.model.dto.CustomerDTO;
import br.com.eclipse.eclipsehotel.repository.CustomerRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
  private final CustomerRepository customerRepository;

  public CustomerService(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  public CustomerDTO create(CustomerDTO dto) {
    Customer newCustomer = new Customer(dto.getName(), dto.getEmail(), dto.getPhone());
    customerRepository.save(newCustomer);
    return new CustomerDTO(newCustomer.getId(), newCustomer.getName(), newCustomer.getEmail(), newCustomer.getPhone());
  }

  protected Customer findById(String id) {
    return customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
  }

  @Cacheable("customer")
  public CustomerDTO get(String id) {
    Customer customer = findById(id);
    return new CustomerDTO(customer.getId(), customer.getName(), customer.getEmail(), customer.getPhone());
  }

  public CustomerDTO update(String customerId, CustomerDTO dto) {
    Customer customer = findById(customerId);

    customer.setEmail(dto.getEmail());
    customer.setPhone(dto.getPhone());
    customer.setName(dto.getName());
    customerRepository.save(customer);
    return new CustomerDTO(customer.getId(), customer.getName(), customer.getEmail(), customer.getPhone());
  }

  public void delete(String customerId) {
    Customer customer = findById(customerId);
    customerRepository.delete(customer);
  }
}
