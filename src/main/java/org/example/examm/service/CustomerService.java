package org.example.examm.service;

import org.example.examm.dto.response.CustomerResponse;

public interface CustomerService {
    CustomerResponse getByEmail(String email) ;
}
