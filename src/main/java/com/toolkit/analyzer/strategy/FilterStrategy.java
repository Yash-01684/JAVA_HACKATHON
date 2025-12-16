package com.toolkit.analyzer.strategy;

import java.util.Arrays;

public class FilterStrategy implements AggregationStrategy {
    private final double threshold;
    private final String condition; // "gt" (greater than), "lt" (less than), "eq" (equal)

    public FilterStrategy(double threshold, String condition) {
        this.threshold = threshold;
        this.condition = condition.toLowerCase();
    }

    public FilterStrategy() {
        // Default: count values greater than mean
        this.threshold = 0.0;
        this.condition = "gt";
    }

    @Override
    public double calculate(double[] data) {
        double mean = Arrays.stream(data).average().orElse(0.0);
        double filterThreshold = (threshold == 0.0) ? mean : threshold;
        
        return Arrays.stream(data)
                .filter(value -> {
                    switch (condition) {
                        case "gt":
                            return value > filterThreshold;
                        case "lt":
                            return value < filterThreshold;
                        case "eq":
                            return Math.abs(value - filterThreshold) < 0.0001;
                        case "gte":
                            return value >= filterThreshold;
                        case "lte":
                            return value <= filterThreshold;
                        default:
                            return value > filterThreshold;
                    }
                })
                .count();
    }

    @Override
    public String getResultName() {
        return "Filtered Count";
    }
}

