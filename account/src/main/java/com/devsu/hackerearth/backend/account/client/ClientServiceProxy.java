package com.devsu.hackerearth.backend.account.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.devsu.hackerearth.backend.account.exception.ClientNotFoundException;
import com.devsu.hackerearth.backend.account.exception.GlobalCustomException;
import com.devsu.hackerearth.backend.account.model.dto.ClientDto;

@Service
public class ClientServiceProxy {
    @Autowired
    private RestTemplate restTemplate;

    private final String clientServiceUrl = "http://localhost:8001/api/clients";

    public ClientDto getClientById (Long id) {
        try {
            return restTemplate.getForObject(clientServiceUrl + "/" + id, ClientDto.class);
        } catch (HttpClientErrorException exception){
            throw new ClientNotFoundException(id);
        } catch  (Exception exception) {
            throw new GlobalCustomException(exception);
        }
    }
}
