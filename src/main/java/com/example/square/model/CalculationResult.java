package com.example.square.model;

import java.util.UUID;

public class CalculationResult {
    private UUID id;
    private Integer input;
    private Integer result;

    public CalculationResult(UUID id, Integer input, Integer result) {
        this.id = id;
        this.input = input;
        this.result = result;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public Integer getInput() { return input; }
    public void setInput(Integer input) { this.input = input; }

    public Integer getResult() { return result; }
    public void setResult(Integer result) { this.result = result; }
}
