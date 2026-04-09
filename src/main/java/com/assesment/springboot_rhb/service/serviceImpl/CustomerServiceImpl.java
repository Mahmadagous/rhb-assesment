package com.assesment.springboot_rhb.service.serviceImpl;

import com.assesment.springboot_rhb.dto.CustomerDTO;
import com.assesment.springboot_rhb.entity.Customer;
import com.assesment.springboot_rhb.mapper.CustomerMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.assesment.springboot_rhb.repository.CustomerRepository;
import com.assesment.springboot_rhb.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerDTO createCustomer(CustomerDTO dto) {
        Customer customer = CustomerMapper.toEntity(dto);
        Customer saved = customerRepository.save(customer);
        return CustomerMapper.toDTO(saved);
    }

    @Override
    public Page<CustomerDTO> searchCustomers(String name, Pageable pageable) {
        return customerRepository.findByNameContaining(name, pageable)
                .map(CustomerMapper::toDTO);
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    @Override
    public String callExternalAPI() {
        String response = restTemplate.getForObject("https://www.google.com", String.class);
        return response != null ? response.substring(0, Math.min(200, response.length())) : "No response";
    }
}
