package com.toolkit.analyzer;

import com.toolkit.MissingColumnException;
import com.toolkit.analyzer.strategy.AggregationStrategy;
import com.toolkit.data.Dataset;

import java.util.LinkedHashMap;
import java.util.Map;

public class StatAnalyzer implements Analyzer {
    private final AggregationStrategy strategy;

    public StatAnalyzer(AggregationStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public Map<String, Double> analyze(Dataset dataset, String[] columns) throws MissingColumnException {
        Map<String, Double> results = new LinkedHashMap<>();
        for (String column : columns) {
            double[] data = dataset.getColumn(column);
            double result = strategy.calculate(data);
            results.put(column + " " + strategy.getResultName(), result);
        }
        return results;
    }
}
