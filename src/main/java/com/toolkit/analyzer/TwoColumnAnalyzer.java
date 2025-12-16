package com.toolkit.analyzer;

import com.toolkit.MissingColumnException;
import com.toolkit.analyzer.strategy.AggregationStrategy;
import com.toolkit.data.Dataset;

import java.util.LinkedHashMap;
import java.util.Map;

public class TwoColumnAnalyzer implements Analyzer {
    private final AggregationStrategy strategy;

    public TwoColumnAnalyzer(AggregationStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public Map<String, Double> analyze(Dataset dataset, String[] columns) throws MissingColumnException {
        if (columns.length < 2) {
            throw new IllegalArgumentException("This operation requires exactly 2 columns");
        }

        Map<String, Double> results = new LinkedHashMap<>();
        
        // For two-column operations, we compare the first two columns
        double[] firstColumn = dataset.getColumn(columns[0]);
        double[] secondColumn = dataset.getColumn(columns[1]);
        
        // Set the second column in the strategy if it supports it
        if (strategy instanceof com.toolkit.analyzer.strategy.CorrelationStrategy) {
            ((com.toolkit.analyzer.strategy.CorrelationStrategy) strategy).setSecondColumn(secondColumn);
        } else if (strategy instanceof com.toolkit.analyzer.strategy.CovarianceStrategy) {
            ((com.toolkit.analyzer.strategy.CovarianceStrategy) strategy).setSecondColumn(secondColumn);
        } else if (strategy instanceof com.toolkit.analyzer.strategy.RegressionStrategy) {
            ((com.toolkit.analyzer.strategy.RegressionStrategy) strategy).setSecondColumn(secondColumn);
        }
        
        double result = strategy.calculate(firstColumn);
        String resultKey = columns[0] + " vs " + columns[1] + " " + strategy.getResultName();
        results.put(resultKey, result);
        
        return results;
    }
}

