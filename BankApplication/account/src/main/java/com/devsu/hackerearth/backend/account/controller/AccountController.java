package com.devsu.hackerearth.backend.account.controller;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	@GetMapping
	public ResponseEntity<List<AccountDto>> getAll(){
		// api/accounts
		// Get all accounts
		//return null;
		return ResponseEntity.ok(accountService.getAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> get(@PathVariable Long id){
		// api/accounts/{id}
		// Get accounts by id
		//return null;
		AccountDto account = accountService.getById(id);
		if(account == null){
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(accountService.getById(id));
	}

	@PostMapping
	public ResponseEntity<AccountDto> create(@RequestBody AccountDto accountDto){
		// api/accounts
		// Create accounts
		//return null;
		AccountDto createdAccount = accountService.create(accountDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdAccount);
	}

	/*
	@PutMapping("/{id}")
	public ResponseEntity<AccountDto> update(@PathVariable Long id, @RequestBody AccountDto accountDto){
		// api/accounts/{id}
		// Update accounts
		//return null;
		try{
		accountDto.setId(id);
		//AccountDto updateAccount = accountService.update(accountDto);
		return ResponseEntity.ok(accountService.update(accountDto));
		}catch (RuntimeException e){
		return ResponseEntity.notFound().build();
		}

	}
		*/
			@PutMapping("/{id}")
	public ResponseEntity<AccountDto> update(@PathVariable Long id, @RequestBody AccountDto accountDto){
		// api/accounts/{id}
		// Update accounts
		//return null;
		try{
			accountDto.setId(id);
					AccountDto updateAccount = accountService.update(accountDto);

					if(updateAccount == null){
						return ResponseEntity.notFound().build();
					}

		return ResponseEntity.ok(updateAccount);
		}catch (RuntimeException e){
			if("Account no fue encontrado".equals(e.getMessage())){
				return ResponseEntity.notFound().build();
			}
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}

	}


	@PatchMapping("/{id}")
	public ResponseEntity<AccountDto> partialUpdate(@PathVariable Long id, @RequestBody PartialAccountDto partialAccountDto){
		// api/accounts/{id}
		// Partial update accounts
		//return null;


		AccountDto updatedAccount = accountService.partialUpdate(id, partialAccountDto);

		if(updatedAccount == null){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(updatedAccount);
	}

	/*

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		// api/accounts/{id}
		// Delete accounts
		//return null;
		try{
		accountService.deleteById(id);
		return ResponseEntity.noContent().build();
		}catch (RuntimeException e){
		return ResponseEntity.notFound().build();
		}
	}
		*/
   @DeleteMapping("/{id}")
		public ResponseEntity<Void> delete(@PathVariable Long id){
		// api/accounts/{id}
		// Delete accounts
		//return null;
		try{

			AccountDto account = accountService.getById(id);
if(account == null){
			return ResponseEntity.notFound().build();

}

		accountService.deleteById(id);
		return ResponseEntity.noContent().build();
		}catch (RuntimeException e){
		return ResponseEntity.notFound().build();
		}
	}



	//sincronizacion por temas del puerto para las pruebas...
	@GetMapping("/clients/{clientId}/async")
	public CompletableFuture<ResponseEntity<String>> getClientInfoAsync(@PathVariable Long clientId){

return accountService.getClientInfoAsync(clientId).thenApply(ResponseEntity::ok);
	}

		@GetMapping("/clients/async")
	public CompletableFuture<ResponseEntity<String>> getAllClientsAsync(){

return accountService.getAllClients().thenApply(ResponseEntity::ok);
	}

			@PostMapping("/clients/async")
	public CompletableFuture<ResponseEntity<String>> createClientAsync(@RequestBody String clientJson){

return accountService.createClient(clientJson).thenApply(ResponseEntity::ok);
	}

	@PutMapping("/clients/{id}/async")
	public CompletableFuture<ResponseEntity<String>> updateClientAsync(@PathVariable Long id, @RequestBody String clientJson){

return accountService.updateClient(id, clientJson).thenApply(ResponseEntity::ok);
	}

	@PatchMapping("/clients/async/{id}")
	public CompletableFuture<ResponseEntity<String>> partialUpdateClientAsync(@PathVariable Long id, @RequestBody String clientJson){

return accountService.partialUpdateClient(id, clientJson).thenApply(ResponseEntity::ok);
	}

	@DeleteMapping("/clients/{id}/async")
	public CompletableFuture<ResponseEntity<String>> deleteClientAsync(@PathVariable Long id){

return accountService.deleteClient(id).thenApply(ResponseEntity::ok);
	}


	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<String> handleRuntimeException(RuntimeException ex){
		if("Account no fue encontrado".equals(ex.getMessage())){
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
		}
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
	}
}

