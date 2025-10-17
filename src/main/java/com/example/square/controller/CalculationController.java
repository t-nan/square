package com.example.square.controller;

import com.example.square.dto.SquareRequest;
import com.example.square.model.CalculationResult;
import com.example.square.service.CalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CalculationController {

    private final CalculationService calculationService;

    @Autowired
    public CalculationController(CalculationService calculationService) {
        this.calculationService = calculationService;
    }

    @PostMapping("/square")
    public ResponseEntity<CalculationResult> calculateSquare(@RequestBody SquareRequest request) {
        if (request.getNumber() == null) {
            return ResponseEntity.badRequest().build();
        }

        CalculationResult result = calculationService.calculateSquare(request.getNumber());
        return ResponseEntity.ok(result);
    }
}
