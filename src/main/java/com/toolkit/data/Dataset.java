package com.toolkit.data;

import com.toolkit.MalformedDataException;
import com.toolkit.MissingColumnException;

import java.util.List;
import java.util.Map;

public abstract class Dataset {
    protected List<String> headers;
    protected List<double[]> data;

    public abstract void load(String filePath) throws MalformedDataException;

    public List<String> getHeaders() {
        return headers;
    }

    public List<double[]> getData() {
        return data;
    }

    public double[] getColumn(String header) throws MissingColumnException {
        int index = headers.indexOf(header);
        if (index == -1) {
            throw new MissingColumnException("Column '" + header + "' not found.");
        }
        return data.stream().mapToDouble(row -> row[index]).toArray();
    }
}
