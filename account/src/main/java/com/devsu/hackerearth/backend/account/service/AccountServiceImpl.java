package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.client.ClientServiceProxy;
import com.devsu.hackerearth.backend.account.exception.AccountNotFoundException;
import com.devsu.hackerearth.backend.account.exception.ClientNotFoundException;
import com.devsu.hackerearth.backend.account.exception.DuplicateAccountException;
import com.devsu.hackerearth.backend.account.exception.InactiveClientException;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.ClientDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;
import com.devsu.hackerearth.backend.account.util.MapperAccountDto;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private ClientServiceProxy clientServiceProxy;

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public List<AccountDto> getAll() {
        // Get all accounts
        return MapperAccountDto.listToDto(accountRepository.findAll());
    }

    @Override
    public AccountDto getById(Long id) {
        // Get accounts by id
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
        return MapperAccountDto.toDto(account);
    }

    @Override
    public AccountDto create(AccountDto accountDto) {
        // Create account
        // ClientDto client = clientServiceProxy.getClientById(accountDto.getClientId());
        // if (client == null) {
        //     throw new ClientNotFoundException(accountDto.getClientId());
        // }
        // if (!client.isActive()) {
        //     throw new InactiveClientException(client.getId());
        // }
        Optional<Account> existAcount = accountRepository.findByNumber(accountDto.getNumber());
        if (existAcount.isPresent()) {
            throw new DuplicateAccountException(accountDto.getNumber());
        }
        Account newAccount = new Account(accountDto.getNumber(), accountDto.getType(), accountDto.getInitialAmount(),
                accountDto.isActive(), accountDto.getClientId());
        accountRepository.save(newAccount);
        return MapperAccountDto.toDto(newAccount);
    }

    @Override
    public AccountDto update(AccountDto accountDto) {
        // Update account
        Account account = accountRepository.findById(accountDto.getId()).orElseThrow(() -> new AccountNotFoundException(accountDto.getId()));
        Optional<Account> existAcount = accountRepository.findByNumber(accountDto.getNumber());
        if (existAcount.isPresent() && !existAcount.get().getId().equals(account.getId())) {
            throw new DuplicateAccountException(accountDto.getNumber());
        }
        // ClientDto client = clientServiceProxy.getClientById(accountDto.getClientId());
        // if (client == null) {
        //     throw new ClientNotFoundException(accountDto.getClientId());
        // }
        // if (!client.isActive()) {
        //     throw new InactiveClientException(client.getId());
        // }
        account.setActive(accountDto.isActive());
        account.setClientId(accountDto.getClientId());
        account.setInitialAmount(accountDto.getInitialAmount());
        account.setNumber(accountDto.getNumber());
        account.setType(accountDto.getType());
        accountRepository.save(account);
        return MapperAccountDto.toDto(account);
    }

    @Override
    public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto) {
        // Partial update account
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
        account.setActive(partialAccountDto.isActive());
        accountRepository.save(account);
        return MapperAccountDto.toDto(account);
    }

    @Override
    public void deleteById(Long id) {
        // Delete account
        accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
        // se eliminan manualmente las transacciones de la cuenta al no existir la
        // relacion entre las entidades,
        List<Transaction> transactions = transactionRepository.findByAccountId(id);
        transactionRepository.deleteAll(transactions);
        accountRepository.deleteById(id);
    }

}
