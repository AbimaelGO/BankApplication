package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;

public interface AccountService {

    public List<AccountDto> getAll();
	public AccountDto getById(Long id);
	public AccountDto create(AccountDto accountDto);
	public AccountDto update(AccountDto accountDto);
	public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto);
	public void deleteById(Long id);

	//Conectar metodos para el CRUD de client desde el puerto 8080 (el IDE no me permite tener 2 puertos...opte por realizarlo de esta manera:)
	public CompletableFuture<String> getClientInfoAsync(Long clientId);
	CompletableFuture<String> getAllClients();
	CompletableFuture<String> createClient(String clientJson);
	CompletableFuture<String> updateClient(Long clientId, String clientJson);
	CompletableFuture<String> partialUpdateClient(Long clientId, String clientJson);
	CompletableFuture<String> deleteClient(Long clientId);


}
