package com.devsu.hackerearth.backend.account.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.client.ClientServiceProxy;
import com.devsu.hackerearth.backend.account.exception.AccountNotActiveException;
import com.devsu.hackerearth.backend.account.exception.AccountNotFoundException;
import com.devsu.hackerearth.backend.account.exception.ClientNotFoundException;
import com.devsu.hackerearth.backend.account.exception.NotCapitalException;
import com.devsu.hackerearth.backend.account.exception.TransactionNotFoundException;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.ClientDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;
import com.devsu.hackerearth.backend.account.util.MapperTransactionDto;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private ClientServiceProxy clientServiceProxy;

    private final TransactionRepository transactionRepository;

    private final AccountRepository accountRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public List<TransactionDto> getAll() {
        // Get all transactions
        return MapperTransactionDto.listToDto(transactionRepository.findAll());
    }

    @Override
    public TransactionDto getById(Long id) {
        // Get transactions by id
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException("Transaction not found with id " + id));
        return MapperTransactionDto.toDto(transaction);
    }

    @Override
    public TransactionDto create(TransactionDto transactionDto) {
        // Create transaction
        Account account = accountRepository.findById(transactionDto.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(transactionDto.getAccountId()));
        if (!account.isActive()) {
            throw new AccountNotActiveException(account.getId());
        }
        double newBalance = account.getInitialAmount() + transactionDto.getAmount();
        if (newBalance < 0) {
            throw new NotCapitalException();
        }
        account.setInitialAmount(newBalance);
        accountRepository.save(account);
        Transaction transaction = new Transaction(new Date(), transactionDto.getType(),
                transactionDto.getAmount(), newBalance, transactionDto.getAccountId());
        transactionRepository.save(transaction);
        return MapperTransactionDto.toDto(transaction);
    }

    @Override
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
            Date dateTransactionEnd) {
        // Report
        if (clientId == null || dateTransactionStart == null || dateTransactionEnd == null) {
            throw new IllegalArgumentException("client Id and date range must not be null");
        }
        // ClientDto client = clientServiceProxy.getClientById(clientId);
        // if (client == null) {
        //     throw new ClientNotFoundException(clientId);
        // }
        List<Account> accounts = accountRepository.findByClientId(clientId);
        List<BankStatementDto> reports = new ArrayList<>();
        for (Account account : accounts) {
            List<Transaction> transactions = transactionRepository.findByAccountIdAndDateBetween(account.getId(),
                    dateTransactionStart, dateTransactionEnd);
            for (Transaction transaction : transactions) {
                BankStatementDto bankStatementDto = new BankStatementDto(transaction.getDate(),String.valueOf(account.getClientId()),
                        // client.getName(),
                        account.getNumber(), account.getType(), account.getInitialAmount(), account.isActive(),
                        transaction.getType(),
                        transaction.getAmount(), transaction.getBalance());
                reports.add(bankStatementDto);
            }
        }
        return reports;
    }

    @Override
    public TransactionDto getLastByAccountId(Long accountId) {
        // If you need it
        Transaction transaction = transactionRepository.findFirstByAccountIdOrderByDateDesc(accountId)
                .orElseThrow(() -> new TransactionNotFoundException(
                        "No transaction found for account with id " + accountId));
        return MapperTransactionDto.toDto(transaction);
    }

    @Override
    public void deleteTransactionById(Long transactionId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException("Transaction not found with id " + transactionId));
        Account account = accountRepository.findById(transaction.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(transaction.getAccountId()));
        if (!account.isActive()) {
            throw new AccountNotActiveException(account.getId());
        }
        double revertBalance = account.getInitialAmount() - transaction.getAmount();
        if (revertBalance < 0) {
            throw new IllegalStateException("Can not delete transaction: resulting balance would be negative");
        }
        account.setInitialAmount(revertBalance);
        accountRepository.save(account);
        transactionRepository.deleteById(transactionId);
    }

}
