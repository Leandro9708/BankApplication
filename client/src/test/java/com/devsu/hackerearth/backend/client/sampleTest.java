package com.devsu.hackerearth.backend.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.devsu.hackerearth.backend.client.controller.ClientController;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;
import com.devsu.hackerearth.backend.client.service.ClientService;
import com.devsu.hackerearth.backend.client.util.MapperClientDto;

// @SpringBootTest

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class sampleTest {

    @Autowired
    private ClientController clientControllerAutowired;

    @Autowired
    private ClientRepository clientRepository;

    private ClientService clientService = mock(ClientService.class);
    private ClientController clientController = new ClientController(clientService);

    @Test
    void createClientTest() {
        // Arrange
        ClientDto newClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        ClientDto createdClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999",
                true);
        when(clientService.create(newClient)).thenReturn(createdClient);

        // Act
        ResponseEntity<ClientDto> response = clientController.create(newClient);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdClient, response.getBody());
    }

    @Test
    void clientEntityTest() {
        Client client = new Client("00000000000", "Leandro", "1234", "M", 28, "Avenida Brasil", "+593 987825975", true);
        assertEquals("00000000000", client.getDni());
        assertEquals("Leandro", client.getName());
        assertEquals("1234", client.getPassword());
        assertEquals("M", client.getGender());
        assertEquals(28, client.getAge());
        assertEquals("Avenida Brasil", client.getAddress());
        assertEquals("+593 987825975", client.getPhone());
        assertEquals(true, client.isActive());
    }

    @Test
    void toDtoTest() {
        Client client = new Client("00000000000", "Leandro", "1234", "M", 28, "Avenida Brasil", "+593 987825975", true);
        client.setId(1L);
        ClientDto clientDto = MapperClientDto.toDto(client);

        assertEquals(1L, clientDto.getId());
        assertEquals("00000000000", clientDto.getDni());
        assertEquals("Leandro", clientDto.getName());
        assertNull(clientDto.getPassword());
        assertEquals("M", clientDto.getGender());
        assertEquals(28, clientDto.getAge());
        assertEquals("Avenida Brasil", clientDto.getAddress());
        assertEquals("+593 987825975", clientDto.getPhone());
        assertEquals(true, clientDto.isActive());
    }

    // prueba integrada
    @Test
    void createClientIntegrationTest() {
        ClientDto client = new ClientDto(null, "1234567891", "leandro", "leandroPassword", "M", 28, "Avenida Brasil",
                "987825975", true);
        ResponseEntity<ClientDto> response = clientControllerAutowired.create(client);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("leandro", response.getBody().getName());

        Client saved = clientRepository.findByDni("1234567891").orElse(null);
        assertNotNull(saved);
        assertEquals(28, saved.getAge());
    }
}
