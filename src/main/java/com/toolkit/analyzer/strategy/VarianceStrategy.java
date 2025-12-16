package com.toolkit.analyzer.strategy;

import java.util.Arrays;

public class VarianceStrategy implements AggregationStrategy {
    @Override
    public double calculate(double[] data) {
        double mean = Arrays.stream(data).average().orElse(0.0);
        double variance = Arrays.stream(data)
                                .map(x -> (x - mean) * (x - mean))
                                .sum() / data.length;
        return variance;
    }

    @Override
    public String getResultName() {
        return "Variance";
    }
}
