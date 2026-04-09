package com.assesment.springboot_rhb.controller;

import com.assesment.springboot_rhb.dto.AccountDTO;
import com.assesment.springboot_rhb.dto.CustomerDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.assesment.springboot_rhb.service.AccountService;
import com.assesment.springboot_rhb.service.CustomerService;

@RestController
@RequestMapping("/v1/api")
public class BankController {

    private final CustomerService customerService;
    private final AccountService accountService;

    public BankController(CustomerService customerService, AccountService accountService) {
        this.customerService = customerService;
        this.accountService = accountService;
    }

    //Create customer profule
    @PostMapping("/customer")
    public ResponseEntity<CustomerDTO> createCustomer(@RequestBody CustomerDTO customerDTO) {
        CustomerDTO created = customerService.createCustomer(customerDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    //Search for the customer
    @GetMapping("/customers/search")
    public ResponseEntity<Page<CustomerDTO>> searchCustomers(
            @RequestParam String name,
            @RequestParam int page,
            @RequestParam int size) {
        Page<CustomerDTO> results = customerService.searchCustomers(name, PageRequest.of(page, size));
        return ResponseEntity.ok(results);
    }


    @PutMapping("/customer/{id}")
    public ResponseEntity<CustomerDTO> updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerDTO customerDTO) {
        customerDTO.setId(id);
        CustomerDTO updated = customerService.createCustomer(customerDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/customer/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/customer/external")
    public ResponseEntity<String> callExternal() {
        String result = customerService.callExternalAPI();
        return ResponseEntity.ok(result);
    }

    @PostMapping("/accounts")
    public ResponseEntity<AccountDTO> createAccount(@RequestBody AccountDTO accountDTO) {
        AccountDTO created = accountService.createAccount(accountDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/accounts/search")
    public ResponseEntity<Page<AccountDTO>> searchAccountsByCustomer(
            @RequestParam String customerName,
            @RequestParam int page,
            @RequestParam int size) {
        Page<AccountDTO> results = accountService.findAccountsByCustomerName(customerName, PageRequest.of(page, size));
        return ResponseEntity.ok(results);
    }
}
