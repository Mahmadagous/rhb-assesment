package com.assesment.springboot_rhb.mapper;

import com.assesment.springboot_rhb.dto.AccountDTO;
import com.assesment.springboot_rhb.dto.CustomerDTO;
import com.assesment.springboot_rhb.entity.Account;
import com.assesment.springboot_rhb.entity.Customer;

import java.util.stream.Collectors;

public class CustomerMapper {
    public static CustomerDTO toDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());

        if (customer.getAccounts() != null) {
            dto.setAccounts(customer.getAccounts().stream()
                    .map(CustomerMapper::toAccountDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    public static Customer toEntity(CustomerDTO dto) {
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        // Accounts can be set separately if needed
        return customer;
    }

    public static AccountDTO toAccountDTO(Account account) {
        AccountDTO dto = new AccountDTO();
        dto.setId(account.getId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setBalance(account.getBalance());
        dto.setCustomerId(account.getCustomer() != null ? account.getCustomer().getId() : null);
        return dto;
    }

    public static Account toAccountEntity(AccountDTO dto) {
        Account account = new Account();
        account.setId(dto.getId());
        account.setAccountNumber(dto.getAccountNumber());
        account.setBalance(dto.getBalance());
        // Customer should be set in service
        return account;
    }


}
