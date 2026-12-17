package com.devsu.hackerearth.backend.client.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.service.ClientService;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

	private final ClientService clientService;

	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}

	@GetMapping
	public ResponseEntity<List<ClientDto>> getAll(){
		// api/clients
		// Get all clients
		//return null;
		List<ClientDto> clients = clientService.getAll();
		return ResponseEntity.ok(clients);
	}
/*
	@GetMapping("/{id}")
	public ResponseEntity<ClientDto> get(@PathVariable Long id){
		// api/clients/{id}
		// Get clients by id
		//return null;
		try{
			return ResponseEntity.ok(clientService.getById(id));
		}catch (RuntimeException e){
		return ResponseEntity.notFound().build();
		}
	}
		*/
			@GetMapping("/{id}")
	public ResponseEntity<ClientDto> get(@PathVariable Long id){
		// api/clients/{id}
		// Get clients by id
		//return null;
		try{
			ClientDto client =  clientService.getById(id);
			if(client == null){
				return ResponseEntity.notFound().build();
			}
			return ResponseEntity.ok(client);

		}catch (RuntimeException e){
		return ResponseEntity.notFound().build();
		}
	}

	@PostMapping
	public ResponseEntity<ClientDto> create(@RequestBody ClientDto clientDto){
		// api/clients
		// Create client
		//return null;
		ClientDto createdClient = clientService.create(clientDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdClient);
	}
/*
	@PutMapping("/{id}")
	public ResponseEntity<ClientDto> update(@PathVariable Long id, @RequestBody ClientDto clientDto){
		// api/clients/{id}
		// Update client
		//return null;
		try{
			clientService.getById(id);
			clientDto.setId(id);
			return ResponseEntity.ok(clientService.update(clientDto));
		}catch (RuntimeException e){
		return ResponseEntity.notFound().build();
		}
	}


*/
			@PutMapping("/{id}")
	public ResponseEntity<ClientDto> update(@PathVariable Long id, @RequestBody ClientDto clientDto){
		// api/clients/{id}
		// Update client
		//return null;
		try{
			clientDto.setId(id);
			ClientDto updateClient = clientService.update(clientDto);

			if(updateClient == null){
return ResponseEntity.notFound().build();
			}
return ResponseEntity.ok(updateClient);
		}catch (RuntimeException e){
		//return ResponseEntity.notFound().build();
		if("Cliente no encontrado".equals(e.getMessage())){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}



		@PatchMapping("/{id}")
	public ResponseEntity<ClientDto> partialUpdate(@PathVariable Long id, @RequestBody PartialClientDto partialClientDto){
		//api/accounts/{id}
		// Partial update accounts
		//return null;
		try{
		ClientDto updatedClient = clientService.partialUpdate(id, partialClientDto);
		if(updatedClient == null){
		return ResponseEntity.notFound().build();

		}
				return ResponseEntity.ok(updatedClient);

		}catch (RuntimeException e){
			return ResponseEntity.notFound().build();
		}
	}
/*
	@PatchMapping("/{id}")
	public ResponseEntity<ClientDto> partialUpdate(@PathVariable Long id, @RequestBody PartialClientDto partialClientDto){
		//api/accounts/{id}
		// Partial update accounts
		//return null;
		try{
		ClientDto updatedClient = clientService.partialUpdate(id, partialClientDto);
		return ResponseEntity.ok(updatedClient);
		}catch (RuntimeException e){
			return ResponseEntity.notFound().build();
		}
	}



	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		// api/clients/{id}
		// Delete client
		//return null;
		try{
			clientService.getById(id);
		clientService.deleteById(id);
		return ResponseEntity.noContent().build();
		}catch (RuntimeException e){
			return ResponseEntity.notFound().build();
		}
	}
		*/
@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		// api/clients/{id}
		// Delete client
		//return null;
		try{
ClientDto client = clientService.getById(id);
if(client == null){
	return ResponseEntity.notFound().build();

}
		clientService.deleteById(id);
		return ResponseEntity.noContent().build();
		}catch (RuntimeException e){
			return ResponseEntity.notFound().build();
		}
	}

}
