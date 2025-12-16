package com.toolkit.analyzer.strategy;

import java.util.Arrays;

public class SumStrategy implements AggregationStrategy {
    @Override
    public double calculate(double[] data) {
        return Arrays.stream(data).sum();
    }

    @Override
    public String getResultName() {
        return "Sum";
    }
}
