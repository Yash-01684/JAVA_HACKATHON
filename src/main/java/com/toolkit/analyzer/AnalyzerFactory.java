package com.toolkit.analyzer;

import com.toolkit.analyzer.strategy.AverageStrategy;
import com.toolkit.analyzer.strategy.CorrelationStrategy;
import com.toolkit.analyzer.strategy.CovarianceStrategy;
import com.toolkit.analyzer.strategy.FilterStrategy;
import com.toolkit.analyzer.strategy.RegressionStrategy;
import com.toolkit.analyzer.strategy.SumStrategy;
import com.toolkit.analyzer.strategy.VarianceStrategy;

public class AnalyzerFactory {
    public static Analyzer createAnalyzer(String type) {
        switch (type.toLowerCase()) {
            case "sum":
                return new StatAnalyzer(new SumStrategy());
            case "avg":
                return new StatAnalyzer(new AverageStrategy());
            case "variance":
                return new StatAnalyzer(new VarianceStrategy());
            case "filter":
                return new StatAnalyzer(new FilterStrategy());
            case "correlation":
                return new TwoColumnAnalyzer(new CorrelationStrategy());
            case "covariance":
                return new TwoColumnAnalyzer(new CovarianceStrategy());
            case "regression":
                return new TwoColumnAnalyzer(new RegressionStrategy());
            // Other cases for different analyzers can be added here.
            default:
                throw new IllegalArgumentException("Unknown analyzer type: " + type);
        }
    }
}
