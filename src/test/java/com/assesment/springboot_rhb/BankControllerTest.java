package com.assesment.springboot_rhb;

import com.assesment.springboot_rhb.controller.BankController;
import com.assesment.springboot_rhb.dto.AccountDTO;
import com.assesment.springboot_rhb.dto.CustomerDTO;
import com.assesment.springboot_rhb.service.AccountService;
import com.assesment.springboot_rhb.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BankController.class)
public class BankControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    @MockBean
    private AccountService accountService;


    private ObjectMapper objectMapper;
    private CustomerDTO customerDTO;
    private AccountDTO accountDTO;

    @BeforeEach
    void setup() {
        objectMapper = new ObjectMapper();

        customerDTO = new CustomerDTO();
        customerDTO.setId(1L);
        customerDTO.setName("Virat Kohli");
        customerDTO.setEmail("virat.kohli@example.com");

        accountDTO = new AccountDTO();
        accountDTO.setId(1L);
        accountDTO.setAccountNumber("RHB1127727321");
        accountDTO.setBalance(50000.0);
        accountDTO.setCustomerId(1L);
    }


    @Test
    void testCreateCustomer() throws Exception {
        Mockito.when(customerService.createCustomer(any(CustomerDTO.class))).thenReturn(customerDTO);

        mockMvc.perform(post("/rhb-springboot-assessment/api/customer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customerDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Virat Kohli"));
    }

    @Test
    void testSearchCustomers() throws Exception {
        Page<CustomerDTO> page = new PageImpl<>(List.of(customerDTO));
        Mockito.when(customerService.searchCustomers(eq("Virat"), any(PageRequest.class))).thenReturn(page);

        mockMvc.perform(get("/rhb-springboot-assessment/api/customers/search")
                        .param("name", "Virat")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].email").value("virat.kohli@example.com"));
    }

    @Test
    void testUpdateCustomer() throws Exception {
        Mockito.when(customerService.createCustomer(any(CustomerDTO.class))).thenReturn(customerDTO);

        mockMvc.perform(put("/rhb-springboot-assessment/api/customers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customerDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testDeleteCustomer() throws Exception {
        mockMvc.perform(delete("/rhb-springboot-assessment/api/customers/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testCallExternalAPI() throws Exception {
        Mockito.when(customerService.callExternalAPI()).thenReturn("External API called");

        mockMvc.perform(get("/rhb-springboot-assessment/api/customers/external"))
                .andExpect(status().isOk())
                .andExpect(content().string("External API called"));
    }

    // ------------------- Account Tests Cases -------------------

    @Test
    void testCreateAccount() throws Exception {
        Mockito.when(accountService.createAccount(any(AccountDTO.class))).thenReturn(accountDTO);

        mockMvc.perform(post("/rhb-springboot-assessment/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(accountDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountNumber").value("RHB1127727321"));
    }

    @Test
    void testSearchAccountsByCustomer() throws Exception {
        Page<AccountDTO> page = new PageImpl<>(List.of(accountDTO));
        Mockito.when(accountService.findAccountsByCustomerName(eq("Virat"), any(PageRequest.class))).thenReturn(page);

        mockMvc.perform(get("/rhb-springboot-assessment/api/accounts/search")
                        .param("customerName", "Virat")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].balance").value(50000.0));
    }
}
