package br.com.eclipse.eclipsehotel.controller;

import br.com.eclipse.eclipsehotel.exception.BadRequestException;
import br.com.eclipse.eclipsehotel.model.Customer;
import br.com.eclipse.eclipsehotel.model.dto.CustomerDTO;
import br.com.eclipse.eclipsehotel.model.dto.JsonResponse;
import br.com.eclipse.eclipsehotel.service.CustomerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {
  private final CustomerService customerService;

  public CustomerController(CustomerService customerService) {
    this.customerService = customerService;
  }

  @PostMapping
  public ResponseEntity<JsonResponse> create(@Valid @RequestBody CustomerDTO dto) {
    Customer customer = customerService.create(dto);
    CustomerDTO responseDto = new CustomerDTO(customer.getId(), customer.getEmail(), customer.getPhone(), customer.getName(), customer.getAddress());
    JsonResponse response = new JsonResponse(true, "Customer created", responseDto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  public ResponseEntity<JsonResponse> get(@PathVariable String id) {
    if (id == null || id.isEmpty()) {
      throw new BadRequestException("Customer id cannot be empty");
    }

    Customer customer = customerService.get(id);
    CustomerDTO responseDto = new CustomerDTO(customer.getId(), customer.getEmail(), customer.getPhone(), customer.getName(), customer.getAddress());
    JsonResponse response = new JsonResponse(true, "Customer found", responseDto);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<JsonResponse> update(@PathVariable String id, @Valid @RequestBody CustomerDTO dto) {
    if (id == null || id.isEmpty()) {
      throw new BadRequestException("Customer id cannot be empty");
    }

    Customer customer = customerService.update(id, dto);
    CustomerDTO responseDto = new CustomerDTO(customer.getId(), customer.getEmail(), customer.getPhone(), customer.getName(), customer.getAddress());
    JsonResponse response = new JsonResponse(true, "Customer updated", responseDto);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<JsonResponse> delete(@PathVariable String id) {
    if (id == null || id.isEmpty()) {
      throw new BadRequestException("Customer id cannot be empty");
    }

    customerService.delete(id);
    JsonResponse response = new JsonResponse(true, "Customer deleted", null);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }
}
