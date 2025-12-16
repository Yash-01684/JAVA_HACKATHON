package com.toolkit.analyzer.strategy;

import java.util.Arrays;

public class CovarianceStrategy implements AggregationStrategy {
    private double[] secondColumn;

    public CovarianceStrategy(double[] secondColumn) {
        this.secondColumn = secondColumn;
    }

    public CovarianceStrategy() {
        this.secondColumn = null;
    }

    public void setSecondColumn(double[] secondColumn) {
        this.secondColumn = secondColumn;
    }

    @Override
    public double calculate(double[] data) {
        if (secondColumn == null || data.length != secondColumn.length) {
            throw new IllegalArgumentException("Covariance requires two columns of equal length");
        }

        double meanX = Arrays.stream(data).average().orElse(0.0);
        double meanY = Arrays.stream(secondColumn).average().orElse(0.0);

        double covariance = 0.0;
        for (int i = 0; i < data.length; i++) {
            covariance += (data[i] - meanX) * (secondColumn[i] - meanY);
        }

        return covariance / data.length;
    }

    @Override
    public String getResultName() {
        return "Covariance";
    }
}

