package com.example.bank_account_service.mappers;

import com.example.bank_account_service.dto.BankAccountRequestDTO;
import com.example.bank_account_service.dto.BankAccountResponceDTO;
import com.example.bank_account_service.entities.BankAccount;
import com.fasterxml.jackson.databind.util.BeanUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public BankAccountResponceDTO fromBankAccountDTO(BankAccount bankAccount){
        BankAccountResponceDTO bankAccountResponceDTO = new BankAccountResponceDTO();
        BeanUtils.copyProperties(bankAccount, bankAccountResponceDTO);
        return bankAccountResponceDTO;
    }
}
