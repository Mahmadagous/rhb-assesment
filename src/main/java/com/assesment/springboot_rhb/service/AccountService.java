package com.assesment.springboot_rhb.service;


import com.assesment.springboot_rhb.dto.AccountDTO;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;

public interface AccountService {
    AccountDTO createAccount(AccountDTO dto);

    Page<AccountDTO> findAccountsByCustomerName(String customerName, Pageable pageable);
}
