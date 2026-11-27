package com.example.jdbc_lazy_connections;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class SlowRemoteClient {

    private static final long DELAY = 2000;
    private final RestClient client = RestClient.builder().baseUrl("https://www.jsonplaceholder.typicode.com").build();

    public String fetchName(Long userId) {
        User user = client.get()
                .uri("/users/{id}")
                .retrieve()
                .body(User.class);

        sleep(DELAY);

        return user != null ? user.name() : "Unknown User " + userId;
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("InterruptedException");
        }
    }

    record User(Long id, String name) {};
}
