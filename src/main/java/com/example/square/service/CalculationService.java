package com.example.square.service;

import com.example.square.model.CalculationResult;
import com.example.square.repository.CalculationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CalculationService {

    private final CalculationRepository calculationRepository;

    @Autowired
    public CalculationService(CalculationRepository calculationRepository) {
        this.calculationRepository = calculationRepository;
    }

    public CalculationResult calculateSquare(Integer number) {
        Integer result = number * number;
        UUID id = UUID.randomUUID();
        CalculationResult calculationResult = new CalculationResult(id, number, result);
        return calculationRepository.save(calculationResult);
    }
}
