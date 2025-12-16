package com.toolkit.analyzer.strategy;

import java.util.Arrays;

public class RegressionStrategy implements AggregationStrategy {
    private double[] secondColumn;

    public RegressionStrategy(double[] secondColumn) {
        this.secondColumn = secondColumn;
    }

    public RegressionStrategy() {
        this.secondColumn = null;
    }

    public void setSecondColumn(double[] secondColumn) {
        this.secondColumn = secondColumn;
    }

    @Override
    public double calculate(double[] data) {
        // Calculate slope: slope = Σ(xy) / Σ(x²) or
        // slope = (nΣxy - ΣxΣy) / (nΣx² - (Σx)²)
        if (secondColumn == null || data.length != secondColumn.length) {
            throw new IllegalArgumentException("Regression requires two columns of equal length");
        }

        double sumX = Arrays.stream(data).sum();
        double sumY = Arrays.stream(secondColumn).sum();
        double sumXY = 0.0;
        double sumX2 = 0.0;

        for (int i = 0; i < data.length; i++) {
            sumXY += data[i] * secondColumn[i];
            sumX2 += data[i] * data[i];
        }

        int n = data.length;
        double denominator = n * sumX2 - sumX * sumX;
        
        if (Math.abs(denominator) < 0.0001) {
            return 0.0; // Avoid division by zero
        }

        // Slope = (nΣxy - ΣxΣy) / (nΣx² - (Σx)²)
        double slope = (n * sumXY - sumX * sumY) / denominator;
        return slope;
    }

    @Override
    public String getResultName() {
        return "Slope";
    }
}

