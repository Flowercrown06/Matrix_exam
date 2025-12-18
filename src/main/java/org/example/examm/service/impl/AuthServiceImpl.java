package org.example.examm.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.examm.dao.entity.CustomerEntity;
import org.example.examm.dao.repository.CustomerRepository;
import org.example.examm.dto.request.LoginRequest;
import org.example.examm.dto.request.SignUpRequest;
import org.example.examm.service.AuthService;
import org.example.examm.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final PasswordEncoder passwordEncoder;
    private final CustomerRepository repository;
    private final JwtUtil jwtUtil;


//    @Override
//    public void signUp(SignUpRequest signUpRequest) {
//        log.info("ActionLog.signUp.start username:{}",signUpRequest.getUsername());
//        customerRepository.save(new CustomerEntity(null,signUpRequest.getUsername(),
//                passwordEncoder.encode(signUpRequest.getPassword()),null,null));
//        log.info("ActionLog.signUp.end username:{}",signUpRequest.getUsername());
//    }
    @Override
    public void register(SignUpRequest req) {

        CustomerEntity customer = new CustomerEntity();
        customer.setEmail(req.getEmail());
        customer.setFirstName(req.getFirstName());
        customer.setLastName(req.getLastName());
        customer.setPassword(passwordEncoder.encode(req.getPassword()));


        repository.save(customer);
    }


//    @Override
//    public String login(LoginRequest request) {
//        var customer = customerRepository.findByEmail(request.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (!customer.getPassword().equals(request.getPassword())) {
//            throw new RuntimeException("Invalid password");
//        }
//
//        return jwtUtil.generateAccessToken(customer.getFirstName());
//    }

    @Override
    public String login(LoginRequest req) {

        CustomerEntity customer = repository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(req.getPassword(), customer.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateAccessToken(customer.getEmail());
    }
}

