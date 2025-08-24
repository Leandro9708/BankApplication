package com.devsu.hackerearth.backend.account.util;

import java.util.List;
import java.util.stream.Collectors;

import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;

public class MapperTransactionDto {
    public static TransactionDto toDto(Transaction transaction) {
        return new TransactionDto(transaction.getId(), transaction.getDate(), transaction.getType(), 
            transaction.getAmount(), transaction.getBalance(), transaction.getAccountId());
    }
    public static List<TransactionDto> listToDto(List<Transaction> transactions) {
        return transactions.stream().map(MapperTransactionDto::toDto).collect(Collectors.toList());
    }
}
