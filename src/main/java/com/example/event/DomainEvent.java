package com.example.event;

import java.time.LocalDateTime;

public interface DomainEvent {
    String getAggregateId();

    LocalDateTime getCreatedAt();
}