package com.devsu.hackerearth.backend.client.util;

import java.util.List;
import java.util.stream.Collectors;

import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;

public class MapperClientDto {

    public static ClientDto toDto(Client client) {
        // al este dto solo usarse para devolver le seteo null la contrasenha
        return new ClientDto(client.getId(), client.getDni(), client.getName(), null,
                client.getGender(), client.getAge(), client.getAddress(), client.getPhone(), client.isActive());
    }

    public static List<ClientDto> listToDto(List<Client> client) {
        return client.stream().map(MapperClientDto::toDto).collect(Collectors.toList());
    }

}
