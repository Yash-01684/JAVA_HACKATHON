package com.toolkit.data;

import com.toolkit.MalformedDataException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CsvDataset extends Dataset {

    @Override
    public void load(String filePath) throws MalformedDataException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            if (line == null || line.isEmpty()) {
                throw new MalformedDataException("CSV file is empty or has an empty first line.");
            }
            headers = Arrays.asList(line.split(","));
            data = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                try {
                    double[] row = Arrays.stream(line.split(","))
                                         .mapToDouble(Double::parseDouble)
                                         .toArray();
                    if (row.length != headers.size()) {
                        throw new MalformedDataException("Row length does not match header length.");
                    }
                    data.add(row);
                } catch (NumberFormatException e) {
                    throw new MalformedDataException("Invalid numeric value in data row.");
                }
            }
        } catch (IOException e) {
            throw new MalformedDataException("Error reading CSV file: " + e.getMessage());
        }
    }
}
