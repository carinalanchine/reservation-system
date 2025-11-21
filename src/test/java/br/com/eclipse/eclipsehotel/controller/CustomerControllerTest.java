package br.com.eclipse.eclipsehotel.controller;

import br.com.eclipse.eclipsehotel.dto.AddressDTO;
import br.com.eclipse.eclipsehotel.dto.CustomerDTO;
import br.com.eclipse.eclipsehotel.service.CustomerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CustomerController.class)
public class CustomerControllerTest {
  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;
  @MockitoBean
  private CustomerService customerService;

  @Test
  void createTest() throws Exception {
    CustomerDTO inputDto = new CustomerDTO("João","joao@gmail.com", "992323", "24210000");
    CustomerDTO outputDto = new CustomerDTO("sdsd-sdsd", "João",
            "joao@gmail.com", "992323", new AddressDTO());
    Mockito.when(customerService.create(Mockito.any())).thenReturn(outputDto);

    mockMvc.perform(post("/customers")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(inputDto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.message").value("Customer created"))
            .andExpect(jsonPath("$.data.id").value("sdsd-sdsd"))
            .andExpect(jsonPath("$.data.name").value("João"))
            .andExpect(jsonPath("$.data.email").value("joao@gmail.com"))
            .andExpect(jsonPath("$.data.phone").value("992323"))
            .andExpect(jsonPath("$.data.address").exists())
            .andExpect(jsonPath("$.timestamp").exists());

    Mockito.verify(customerService, Mockito.times(1)).create(Mockito.any());
  }

  @Test
  void getTest() throws Exception {
    String customerId = "sdsd-sdsd";
    CustomerDTO outputDto = new CustomerDTO(customerId,
            "João", "joao@gmail.com", "992323", new AddressDTO());
    Mockito.when(customerService.get(customerId)).thenReturn(outputDto);

    mockMvc.perform(get("/customers/{customerId}", customerId).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.message").value("Customer found"))
            .andExpect(jsonPath("$.data.id").value(customerId))
            .andExpect(jsonPath("$.data.name").value("João"))
            .andExpect(jsonPath("$.data.email").value("joao@gmail.com"))
            .andExpect(jsonPath("$.data.phone").value("992323"))
            .andExpect(jsonPath("$.data.address").exists())
            .andExpect(jsonPath("$.timestamp").exists());

    Mockito.verify(customerService, Mockito.times(1)).get(customerId);
  }

  @Test
  void deleteTest() throws Exception {
    String customer = "sdsd-sdsd";
    Mockito.doNothing().when(customerService).delete(customer);

    mockMvc.perform(delete("/customers/{customerId}", customer).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.message").value("Customer deleted"))
            .andExpect(jsonPath("$.timestamp").exists());

    Mockito.verify(customerService, Mockito.times(1)).delete(customer);
  }

  @Test
  void updateTest() throws Exception {
    String customer = "sdsd-sdsd";
    CustomerDTO inputDto = new CustomerDTO(customer,"João","joao@gmail.com", "992323", "24210000");
    CustomerDTO outputDto = new CustomerDTO(customer, "João", "joao@gmail.com", "992323", new AddressDTO());
    Mockito.when(customerService.update(Mockito.eq(customer), Mockito.any())).thenReturn(outputDto);

    mockMvc.perform(put("/customers/{customerId}", customer)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(inputDto))
                    .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.message").value("Customer updated"))
            .andExpect(jsonPath("$.data.id").value(customer))
            .andExpect(jsonPath("$.data.name").value("João"))
            .andExpect(jsonPath("$.data.email").value("joao@gmail.com"))
            .andExpect(jsonPath("$.data.phone").value("992323"))
            .andExpect(jsonPath("$.data.address").exists())
            .andExpect(jsonPath("$.timestamp").exists());

    Mockito.verify(customerService, Mockito.times(1)).update(Mockito.eq(customer), Mockito.any());
  }
}
