package com.example.square.repository;

import com.example.square.model.CalculationResult;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class CalculationRepository {
    private final Map<UUID, CalculationResult> storage = new ConcurrentHashMap<>();

    public CalculationResult save(CalculationResult result) {
        storage.put(result.getId(), result);
        return result;
    }

    public Optional<CalculationResult> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<CalculationResult> findAll() {
        return new ArrayList<>(storage.values());
    }
}
