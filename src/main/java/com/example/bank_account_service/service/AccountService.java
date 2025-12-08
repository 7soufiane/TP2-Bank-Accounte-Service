package com.example.bank_account_service.service;

import com.example.bank_account_service.dto.BankAccountRequestDTO;
import com.example.bank_account_service.dto.BankAccountResponceDTO;
import com.example.bank_account_service.entities.BankAccount;
import com.example.bank_account_service.enums.AccountType;



public interface AccountService {
    public BankAccountResponceDTO addAccount(BankAccountRequestDTO bankAccountDTO);
}
