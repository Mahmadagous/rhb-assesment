package com.assesment.springboot_rhb.service.serviceImpl;

import com.assesment.springboot_rhb.dto.AccountDTO;
import com.assesment.springboot_rhb.entity.Account;
import com.assesment.springboot_rhb.mapper.CustomerMapper;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import com.assesment.springboot_rhb.repository.AccountRepository;
import com.assesment.springboot_rhb.service.AccountService;
import org.springframework.data.domain.Pageable;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDTO createAccount(AccountDTO dto) {
        Account account = CustomerMapper.toAccountEntity(dto);
        Account saved = accountRepository.save(account);
        return CustomerMapper.toAccountDTO(saved);
    }

    @Override
    public Page<AccountDTO> findAccountsByCustomerName(String customerName, Pageable pageable) {
        return accountRepository.findAccountsByCustomerName(customerName, pageable)
                .map(CustomerMapper::toAccountDTO);
    }
}
