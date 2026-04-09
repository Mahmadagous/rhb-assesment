package com.assesment.springboot_rhb.service;

import com.assesment.springboot_rhb.dto.CustomerDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService {

    CustomerDTO createCustomer(CustomerDTO dto);

    Page<CustomerDTO> searchCustomers(String name, Pageable pageable);

    void deleteCustomer(Long id);

    String callExternalAPI();
}
