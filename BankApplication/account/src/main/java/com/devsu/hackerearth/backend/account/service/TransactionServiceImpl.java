package com.devsu.hackerearth.backend.account.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialTransactionDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    /* */
    @Override
    public List<TransactionDto> getAll() {
        // Get all transactions
        // return null;
        return transactionRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());

    }

    @Override
    public TransactionDto getById(Long id) {
        // Get transactions by id
        // return null;
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction no encontrado"));
        return convertToDto(transaction);
    }

    @Override
    public TransactionDto create(TransactionDto transactionDto) {
        // Create transaction
        Account account = accountRepository.findById(transactionDto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Transaction no encontrado"));

        if (!account.isActive()) {
            throw new RuntimeException("Account no esta activo");
        }
        if (transactionDto.getAmount() == 0) {
            throw new RuntimeException("Monto de transaction invalido");
        }

        Transaction lastTransaction = transactionRepository.findAll().stream()
                .filter(t -> transactionDto.getAccountId().equals(t.getAccountId()))
                .max((t1, t2) -> t1.getDate().compareTo(t2.getDate())).orElse(null);

        double previousBalance;
        if (lastTransaction == null) {
            previousBalance = account.getInitialAmount();
        } else {
            previousBalance = lastTransaction.getBalance();
        }

        double newBalance = previousBalance + transactionDto.getAmount();

        if (newBalance < 0) {
            throw new RuntimeException("Saldo no disponible");
        }

        Transaction transaction = new Transaction();

        transaction.setDate(transactionDto.getDate() != null ? transactionDto.getDate() : new Date());

        transaction.setType(transactionDto.getType());
        transaction.setAmount(transactionDto.getAmount());
        transaction.setBalance(newBalance);
        transaction.setAccountId(account.getId());

        Transaction savedTransaction = transactionRepository.save(transaction);
        return convertToDto(savedTransaction);

    }

    @Override
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
            Date dateTransactionEnd) {
        // Report

        List<BankStatementDto> report = new ArrayList<>();
        List<Transaction> transactions = transactionRepository.findAll();

        for (Transaction transaction : transactions) {
            if (transaction.getDate() == null || transaction.getAccountId() == null) {
                continue;
            }
            boolean validDate = !transaction.getDate().before(dateTransactionStart)
                    && !transaction.getDate().after(dateTransactionEnd);

            if (!validDate) {
                continue;
            }
            Account account = accountRepository.findById(transaction.getAccountId()).orElse(null);
            if (account == null || account.getClientId() == null || !account.getClientId().equals(clientId)) {
                continue;
            }
            BankStatementDto dto = new BankStatementDto();
            dto.setDate(transaction.getDate());
            dto.setClient(String.valueOf(clientId));
            dto.setAccountNumber(account.getNumber());
            dto.setAccountType(account.getType());
            dto.setInitialAmount(account.getInitialAmount());
            dto.setActive(account.isActive());
            dto.setTransactionType((transaction.getType()));
            dto.setBalance(transaction.getBalance());
            dto.setAmount(transaction.getAmount());

            report.add(dto);
        }
        return report;
    }

    @Override
    public TransactionDto getLastByAccountId(Long accountId) {
        // If you need it
        return transactionRepository.findAll().stream().filter(t -> accountId.equals(t.getAccountId()))
                .max((t1, t2) -> t1.getDate().compareTo(t2.getDate())).map(this::convertToDto).orElse(null);
    }

    private TransactionDto convertToDto(Transaction transaction) {
        TransactionDto dto = new TransactionDto();
        dto.setId(transaction.getId());
        dto.setDate(transaction.getDate());
        dto.setType(transaction.getType());
        dto.setAmount(transaction.getAmount());
        dto.setBalance(transaction.getBalance());
        dto.setAccountId(transaction.getAccountId());

        return dto;
    }

    @Override
    public TransactionDto update(TransactionDto transactionDto) {
        Transaction transaction = transactionRepository.findById(transactionDto.getId())
                .orElseThrow(() -> new RuntimeException("Transaction no encontrada"));

        transaction.setDate(transactionDto.getDate());
        transaction.setType(transactionDto.getType());
        transaction.setAmount(transactionDto.getAmount());
        transaction.setBalance(transactionDto.getBalance());
        transaction.setAccountId(transactionDto.getAccountId());

        Transaction updatedTransaction = transactionRepository.save(transaction);
        return convertToDto(updatedTransaction);
    }

    @Override
    public void deleteById(Long id) {

        if (!transactionRepository.existsById(id)) {
            throw new RuntimeException("Transaction no encontrada");
        }
        transactionRepository.deleteById(id);
    }

@Override
public TransactionDto partialUpdate(Long id, PartialTransactionDto dto){
    Transaction transaction = transactionRepository.findById(id).orElseThrow(() -> new RuntimeException("Transaction no encontrado"));

    if(dto.getDate() != null ){
        transaction.setDate(dto.getDate());
    }
    if(dto.getType() !=null){
        transaction.setType(dto.getType());
    }

    if(dto.getAmount() !=null){
        transaction.setAmount(dto.getAmount());
    }

       if(dto.getBalance() !=null){
        transaction.setBalance(dto.getBalance());
    }

      if(dto.getAccountid() !=null){
        transaction.setAccountId(dto.getAccountid());
    }
    return convertToDto(transactionRepository.save(transaction));

}
}
