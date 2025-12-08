package com.example.bank_account_service.entities;

import com.example.bank_account_service.enums.AccountType;
import org.springframework.data.rest.core.config.Projection;

@Projection(types = {BankAccount.class}, name="P1")
public interface AccountProjection {
    public String getId();
    public AccountType getAccountType();
    public long getBalance();
}
