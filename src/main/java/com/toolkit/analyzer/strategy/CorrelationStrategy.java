package com.toolkit.analyzer.strategy;

import java.util.Arrays;

public class CorrelationStrategy implements AggregationStrategy {
    private double[] secondColumn;

    public CorrelationStrategy(double[] secondColumn) {
        this.secondColumn = secondColumn;
    }

    public CorrelationStrategy() {
        this.secondColumn = null;
    }

    public void setSecondColumn(double[] secondColumn) {
        this.secondColumn = secondColumn;
    }

    @Override
    public double calculate(double[] data) {
        if (secondColumn == null || data.length != secondColumn.length) {
            throw new IllegalArgumentException("Correlation requires two columns of equal length");
        }

        double meanX = Arrays.stream(data).average().orElse(0.0);
        double meanY = Arrays.stream(secondColumn).average().orElse(0.0);

        double numerator = 0.0;
        double sumSqX = 0.0;
        double sumSqY = 0.0;

        for (int i = 0; i < data.length; i++) {
            double diffX = data[i] - meanX;
            double diffY = secondColumn[i] - meanY;
            numerator += diffX * diffY;
            sumSqX += diffX * diffX;
            sumSqY += diffY * diffY;
        }

        double denominator = Math.sqrt(sumSqX * sumSqY);
        if (denominator == 0.0) {
            return 0.0; // No variation, correlation is undefined, return 0
        }

        return numerator / denominator;
    }

    @Override
    public String getResultName() {
        return "Correlation";
    }
}

