package org.example.examm.dao.repository;

import org.example.examm.dao.entity.CustomerEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CustomerRepository extends CrudRepository<CustomerEntity,Long> {
    Optional<CustomerEntity> findByEmail(String email);
}