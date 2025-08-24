package com.devsu.hackerearth.backend.client.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.client.exception.ClientNotFoundException;
import com.devsu.hackerearth.backend.client.exception.DuplicatedDniException;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;
import com.devsu.hackerearth.backend.client.util.MapperClientDto;

@Service
public class ClientServiceImpl implements ClientService {

	private final ClientRepository clientRepository;

	public ClientServiceImpl(ClientRepository clientRepository) {
		this.clientRepository = clientRepository;
	}

	@Override
	public List<ClientDto> getAll() {
		// Get all clients
		List<Client> clients = clientRepository.findAll();
		// haria lo siguiente con modellMapper
		return MapperClientDto.listToDto(clients);
	}

	@Override
	public ClientDto getById(Long id) {
		// Get clients by id
		Client client = clientRepository.findById(id)
				.orElseThrow(() -> new ClientNotFoundException(id));
		return MapperClientDto.toDto(client);
	}

	@Override
	public ClientDto create(ClientDto clientDto) {
		// Create client
		// encriptar contrasenha y seteo al clientDto

		Optional<Client> existClient = clientRepository.findByDni(clientDto.getDni());
		if (existClient.isPresent()) {
			throw new DuplicatedDniException(clientDto.getDni());
		}
		Client client = new Client(clientDto.getDni(), clientDto.getName(), clientDto.getPassword(),
				clientDto.getGender(), clientDto.getAge(), clientDto.getAddress(), clientDto.getPhone(),
				clientDto.isActive());
		clientRepository.save(client);
		return MapperClientDto.toDto(client);
	}

	@Override
	public ClientDto update(Long id, ClientDto clientDto) {
		// Update client
		Client client = clientRepository.findById(id)
				.orElseThrow(() -> new ClientNotFoundException(id));
		Optional<Client> existClient = clientRepository.findByDni(clientDto.getDni());
		if (existClient.isPresent() && !existClient.get().getId().equals(id)) {
			throw new DuplicatedDniException(clientDto.getDni());
		}
		client.setActive(clientDto.isActive());
		client.setAddress(clientDto.getAddress());
		client.setAge(clientDto.getAge());
		client.setDni(clientDto.getDni());
		client.setGender(clientDto.getGender());
		client.setName(clientDto.getName());
		client.setPhone(clientDto.getPhone());

		if (clientDto.getPassword() != null && !clientDto.getPassword().isBlank()) {
			// encriptaria la nueva contrasenha y la seteara
			client.setPassword(clientDto.getPassword());
		}
		clientRepository.save(client);
		return MapperClientDto.toDto(client);
	}

	@Override
	public ClientDto partialUpdate(Long id, PartialClientDto partialClientDto) {
		// Partial update client
		Client client = clientRepository.findById(id)
				.orElseThrow(() -> new ClientNotFoundException(id));
		client.setActive(partialClientDto.isActive());
		clientRepository.save(client);
		return MapperClientDto.toDto(client);
	}

	@Override
	public void deleteById(Long id) {
		Client client = clientRepository.findById(id)
				.orElseThrow(() -> new ClientNotFoundException(id));
		clientRepository.deleteById(id);
	}
}
