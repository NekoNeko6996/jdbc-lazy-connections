package com.example.jdbc_lazy_connections;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service 
@RequiredArgsConstructor 
public class RegistrationService {

    private final SlowRemoteClient client;
    private final CustomerRepository repository;

    @Transactional 
    public Customer register(Long userId) {
        String name = client.fetchName(userId);

        return repository.save(new Customer(null, name));
    }
}
