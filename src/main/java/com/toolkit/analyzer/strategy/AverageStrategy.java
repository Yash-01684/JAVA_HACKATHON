package com.toolkit.analyzer.strategy;

import java.util.Arrays;

public class AverageStrategy implements AggregationStrategy {
    @Override
    public double calculate(double[] data) {
        return Arrays.stream(data).average().orElse(0.0);
    }

    @Override
    public String getResultName() {
        return "Average";
    }
}
