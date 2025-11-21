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

  public Customer create(CustomerDTO dto) {
    Customer newCustomer = new Customer(dto.getName(), dto.getEmail(), dto.getPhone());
    customerRepository.save(newCustomer);

    return newCustomer;
  }

  @Cacheable("customer")
  public Customer get(String id) {
    return customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
  }

  @Cacheable("customer")
  public Customer getByEmail(String email) {
    return customerRepository.findByEmail(email).orElseThrow(() -> new NotFoundException("Customer not found"));
  }

  public Customer update(String customerId, CustomerDTO dto) {
    Customer customer = get(customerId);

    customer.setEmail(dto.getEmail());
    customer.setPhone(dto.getPhone());
    customer.setName(dto.getName());
    return customerRepository.save(customer);
  }

  public void delete(String customerId) {
    Customer customer = get(customerId);
    customerRepository.delete(customer);
  }
}
