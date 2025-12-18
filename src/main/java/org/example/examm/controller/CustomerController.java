package org.example.examm.controller;
import lombok.RequiredArgsConstructor;
import org.example.examm.dto.response.CustomerResponse;
import org.example.examm.service.CustomerService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping("/{email}")
    public CustomerResponse getUserByEmail (@PathVariable String email ) {
        return customerService.getByEmail(email);
    }
}

