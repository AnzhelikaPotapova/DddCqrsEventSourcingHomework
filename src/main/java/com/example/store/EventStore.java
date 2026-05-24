package com.example.store;

import com.example.event.DomainEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventStore {
    private final Map<String, List<DomainEvent>> events = new HashMap<>();

    public void save(DomainEvent event) {
        events.computeIfAbsent(event.getAggregateId(), id -> new ArrayList<>()).add(event);
        System.out.println("Событие сохранено: " + event.getClass().getSimpleName());
    }

    public List<DomainEvent> getEvents(String aggregateId) {
        return events.getOrDefault(aggregateId, new ArrayList<>());
    }

    public List<DomainEvent> getAllEvents() {
        List<DomainEvent> result = new ArrayList<>();

        for (List<DomainEvent> aggregateEvents : events.values()) {
            result.addAll(aggregateEvents);
        }

        return result;
    }
}