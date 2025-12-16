package com.toolkit.analyzer;

import com.toolkit.data.Dataset;
import com.toolkit.MissingColumnException;

import java.util.Map;

public interface Analyzer {
    Map<String, Double> analyze(Dataset dataset, String[] columns) throws MissingColumnException;
}
