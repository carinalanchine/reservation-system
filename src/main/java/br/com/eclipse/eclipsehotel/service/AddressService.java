package br.com.eclipse.eclipsehotel.service;

import br.com.eclipse.eclipsehotel.model.dto.AddressDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AddressService {
  private final RestTemplate restTemplate;

  public AddressService(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  public AddressDTO getAddressByZipCode(String zipCode) {
    String url = "https://viacep.com.br/ws/"+zipCode+"/json/";
    return restTemplate.getForObject(url, AddressDTO.class, zipCode);
  }
}

