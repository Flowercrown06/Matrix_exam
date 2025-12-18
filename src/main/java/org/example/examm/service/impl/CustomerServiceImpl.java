package org.example.examm.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.examm.dao.entity.CustomerEntity;
import org.example.examm.dao.repository.CustomerRepository;
import org.example.examm.dto.response.CustomerResponse;
import org.example.examm.service.CustomerService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repository;
    @Override
    public CustomerResponse getByEmail(String email) {
        CustomerEntity c = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new CustomerResponse(
                c.getFirstName(),
                c.getLastName(),
                c.getEmail()
        );
    }
}
