package br.com.eclipse.eclipsehotel.service;

import br.com.eclipse.eclipsehotel.exception.ApiException;
import br.com.eclipse.eclipsehotel.model.Address;
import br.com.eclipse.eclipsehotel.dto.AddressDTO;
import br.com.eclipse.eclipsehotel.repository.AddressRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AddressService {
  private final AddressRepository addressRepository;
  private final RestTemplate restTemplate;
  private final ObjectMapper objectMapper;

  public AddressService(AddressRepository addressRepository,RestTemplate restTemplate, ObjectMapper objectMapper) {
    this.restTemplate = restTemplate;
    this.objectMapper = objectMapper;
    this.addressRepository = addressRepository;
  }

  protected Address getAddressByZipCode(String zipCode) {
    JsonNode json = fetchAddressByZipCode(zipCode);
    Address address = new Address();
    address.setStreet(json.path("logradouro").asText(null));
    address.setNeighborhood(json.path("bairro").asText(null));
    address.setState(json.path("estado").asText(null));
    address.setAddressDetails(json.path("localidade").asText(null));
    address.setZipCode(json.path("cep").asText(null) != null
                    ? json.path("cep").asText().replace("-", "")
                    : null
    );

    createAddress(address);
    return address;
  }

  private void createAddress(Address address) {
    addressRepository.save(address);
  }

  private JsonNode fetchAddressByZipCode(String zipCode) {
    try {
      String url = "https://viacep.com.br/ws/" + zipCode + "/json/";
      String json = restTemplate.getForObject(url, String.class);
      return objectMapper.readTree(json);
    } catch (JsonProcessingException e) {
      throw new ApiException("Error on fetching address by zip code api");
    }
  }

  protected AddressDTO buildAddressDTO(Address address) {
    return new AddressDTO(address.getId(),
            address.getZipCode(),
            address.getAddressDetails(),
            address.getState(),
            address.getStreet(),
            address.getNeighborhood()
    );
  }
}

