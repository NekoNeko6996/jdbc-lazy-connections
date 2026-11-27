package com.example.jdbc_lazy_connections;

import org.springframework.data.annotation.Id;

public record Customer(@Id Long id, String name) {
}
