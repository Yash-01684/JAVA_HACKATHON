package com.toolkit.analyzer.strategy;

public interface AggregationStrategy {
    double calculate(double[] data);
    String getResultName();
}
