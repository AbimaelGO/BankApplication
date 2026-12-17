package com.devsu.hackerearth.backend.client.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;

@Service
public class ClientServiceImpl implements ClientService {

	private final ClientRepository clientRepository;

	public ClientServiceImpl(ClientRepository clientRepository) {
		this.clientRepository = clientRepository;
	}

	@Override
	public List<ClientDto> getAll() {
		// Get all clients
		// return null;
		return clientRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
	}

	@Override
	public ClientDto getById(Long id) {
		// Get clients by id
		//return null;
		//Buscar el cliente por el ID
		Client client = clientRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

		return convertToDto(client);
	}

	@Override
	public ClientDto create(ClientDto clientDto) {
		// Create client
		//return null;
		//Metodo para crear cliente

		Client client = new Client();

		client.setDni(clientDto.getDni());
		client.setName(clientDto.getName());
		client.setPassword(clientDto.getPassword());
		client.setGender(clientDto.getGender());
		client.setAge(clientDto.getAge());
		client.setAddress(clientDto.getAddress());
		client.setPhone(clientDto.getPhone());
		client.setActive(clientDto.isActive());

		Client savedClient = clientRepository.save(client);
		return convertToDto(savedClient);
	}

	/*
		@Override
	public ClientDto update(ClientDto clientDto) {
		// Update client
		//return null;
		//METODO para actualizar clientes

		Client client = clientRepository.findById(clientDto.getId()).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
		client.setDni(clientDto.getDni());
		client.setName(clientDto.getName());
		client.setPassword(clientDto.getPassword());
		client.setGender(clientDto.getGender());
		client.setAge(clientDto.getAge());
		client.setAddress(clientDto.getAddress());
		client.setPhone(clientDto.getPhone());
		client.setActive(clientDto.isActive());

		Client updatedClient = clientRepository.save(client);

return convertToDto(updatedClient);
	}

	*/
	@Override
	public ClientDto update(ClientDto clientDto) {
		// Update client
		//return null;
		//METODO para actualizar clientes
		if (clientDto.getId() == null){
			throw new RuntimeException("Cliente no encontrado");
		}


		Client client = clientRepository.findById(clientDto.getId()).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
		client.setDni(clientDto.getDni());
		client.setName(clientDto.getName());
		client.setPassword(clientDto.getPassword());
		client.setGender(clientDto.getGender());
		client.setAge(clientDto.getAge());
		client.setAddress(clientDto.getAddress());
		client.setPhone(clientDto.getPhone());
		client.setActive(clientDto.isActive());

		Client updatedClient = clientRepository.save(client);
System.out.println("ID Recibido para actualizar: " + clientDto.getId());
System.out.println("Clientes registrados: " + clientRepository.count());
return convertToDto(updatedClient);
	}

	@Override
	public ClientDto partialUpdate(Long id, PartialClientDto partialClientDto) {
		// Partial update account
		//return null;
		Client client = clientRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
				client.setActive(partialClientDto.isActive());
		Client updatedClient = clientRepository.save(client);

		return convertToDto(updatedClient);

	}

	@Override
	public void deleteById(Long id) {
		// Delete client
		//Metodo para eliminar cliente por id
		if (!clientRepository.existsById(id)){
			throw new RuntimeException("Cliente no encontrado");
		}
		clientRepository.deleteById(id);
	}

	//Metodo para convertir el Cliente en ClientDTO
	private ClientDto convertToDto(Client client) {
		return new ClientDto(client.getId(), client.getDni(), client.getName(), client.getPassword(), client.getGender(),
				client.getAge(), client.getAddress(), client.getPhone(), client.isActive());
	}
}
