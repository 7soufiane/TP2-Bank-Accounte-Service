package com.example.bank_account_service.dto;

import com.example.bank_account_service.enums.AccountType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data @AllArgsConstructor @NoArgsConstructor
@Builder
public class BankAccountResponceDTO {
    private String id;
    private Date date;
    private Double balance;
    private String currency;
    private AccountType type;
}
