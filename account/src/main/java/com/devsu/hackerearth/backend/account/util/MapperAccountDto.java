package com.devsu.hackerearth.backend.account.util;

import java.util.List;
import java.util.stream.Collectors;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;

public class MapperAccountDto {
    public static AccountDto toDto(Account account) {
        return new AccountDto(account.getId(), account.getNumber(), account.getType(), 
            account.getInitialAmount(), account.isActive(), account.getClientId());
    }
    public static List<AccountDto> listToDto(List<Account> accounts) {
        return accounts.stream().map(MapperAccountDto::toDto).collect(Collectors.toList());
    }
    
}
