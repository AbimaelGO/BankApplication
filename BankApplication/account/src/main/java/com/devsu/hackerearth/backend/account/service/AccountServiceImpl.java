package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

	private final AccountRepository accountRepository;

    //Servicio par la comunicación asincrona con client
    private final ClientAsyncService clientAsyncService;

	public AccountServiceImpl(AccountRepository accountRepository, ClientAsyncService clientAsyncService) {
		this.accountRepository = accountRepository;
        this.clientAsyncService = new ClientAsyncService();
	}

    @Override
    public List<AccountDto> getAll() {
        // Get all accounts
		//return null;
        return accountRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());

    }

    @Override
    public AccountDto getById(Long id) {
        // Get accounts by id
		//return null;
        Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account no fue encontrado"));
        return convertToDto(account);
    }

    @Override
    public AccountDto create(AccountDto accountDto) {
        // Create account
		//return null;
        Account account = new Account();

        account.setNumber(accountDto.getNumber());
        account.setType(accountDto.getType());
        account.setInitialAmount(accountDto.getInitialAmount());
        account.setActive(accountDto.isActive());
        account.setClientId(accountDto.getClientId());

        Account savedAccount = accountRepository.save(account);
        return convertToDto(savedAccount);
    }

    @Override
    public AccountDto update(AccountDto accountDto) {
        // Update account
		//return null;
                Account account = accountRepository.findById(accountDto.getId()).orElseThrow(() -> new RuntimeException("Account no fue encontrado"));
account.setNumber(accountDto.getNumber());
        account.setType(accountDto.getType());
        account.setInitialAmount(accountDto.getInitialAmount());
        account.setActive(accountDto.isActive());
        account.setClientId(accountDto.getClientId());

        Account updatedAccount = accountRepository.save(account);
        return convertToDto(updatedAccount);
    }

    @Override
    public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto) {
        // Partial update account
		//return null;
        Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account no fue encontrado"));
        account.setActive(partialAccountDto.isActive());
Account updateAccount = accountRepository.save(account);
return convertToDto(updateAccount);
    }

    /*
    @Override
    public void deleteById(Long id) {
        // Delete account
        if (!accountRepository.existsById(id)){
            throw new RuntimeException("Account no encontrado");
        }
        accountRepository.deleteById(id);
    }
        */
  @Override
    public void deleteById(Long id) {
        // Delete account
      Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account no encontrado"));
      accountRepository.delete(account);

    }


    private AccountDto convertToDto(Account account){
        return new AccountDto(account.getId(), account.getNumber(), account.getType(), account.getInitialAmount(),account.isActive(),account.getClientId());
    }


    //METODOS PARA SOLVENTAR EL TEMA DE NO PODER LANZAR PETICIONES AL 8001
    @Override
    public CompletableFuture<String> getClientInfoAsync(Long clientid){
        return clientAsyncService.getClientById(clientid);
    }

    @Override
    public CompletableFuture<String> getAllClients(){
        return clientAsyncService.getAllClients();
    }

     @Override
    public CompletableFuture<String> createClient(String clientJson){
        return clientAsyncService.createClient(clientJson);
    }

     @Override
    public CompletableFuture<String> updateClient(Long clientid, String clientJson){
        return clientAsyncService.updateClient(clientid, clientJson);
    }

    @Override
    public CompletableFuture<String> partialUpdateClient(Long clientid, String clientJson){
        return clientAsyncService.partialUpdateClient(clientid, clientJson);
    }

      @Override
    public CompletableFuture<String> deleteClient(Long clientid){
        return clientAsyncService.deleteClient(clientid);
    }

}
