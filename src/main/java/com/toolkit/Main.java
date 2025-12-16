package com.toolkit;

import com.toolkit.analyzer.Analyzer;
import com.toolkit.analyzer.AnalyzerFactory;
import com.toolkit.data.CsvDataset;
import com.toolkit.data.Dataset;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final String INPUT_FILE = "C:\\Users\\pctch\\temp_pct\\dataset.csv";
    private static final String OUTPUT_FILE = "C:\\Users\\pctch\\temp_pct\\analysis.txt";
    private static final String[] OPERATIONS = {"sum", "avg", "variance", "filter", "correlation", "covariance", "regression"};
    private static final String[] OPERATION_NAMES = {"Sum", "Average", "Variance", "Filter", "Correlation", "Covariance", "Regression"};
    private static Dataset dataset;
    private static List<String> availableColumns;

    public static void main(String[] args) {
        try {
            // Load dataset
            dataset = new CsvDataset();
            dataset.load(INPUT_FILE);
            availableColumns = dataset.getHeaders();
            
            System.out.println("Dataset loaded successfully from " + INPUT_FILE);
            System.out.println("Available columns: " + String.join(", ", availableColumns));
            
            if (args.length == 0) {
                // Interactive mode
                interactiveMode();
            } else {
                // Command-line mode
                commandLineMode(args);
            }
        } catch (MalformedDataException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void interactiveMode() {
        Scanner scanner = new Scanner(System.in);
        boolean continueAnalysis = true;

        while (continueAnalysis) {
            displayMenu();
            System.out.print("\nSelect operation (1-7) or 8 to exit: ");
            
            int choice = getValidInput(scanner, 1, 8);
            
            if (choice == 8) {
                System.out.println("\nThank you for using Data Analysis Toolkit!");
                break;
            }

            String operation = OPERATIONS[choice - 1];
            String operationName = OPERATION_NAMES[choice - 1];

            // Get columns from user
            String columnPrompt;
            if (operation.equals("correlation") || operation.equals("covariance") || operation.equals("regression")) {
                columnPrompt = "\nEnter two columns to analyze (comma-separated, e.g., col1,col2): ";
            } else {
                columnPrompt = "\nEnter columns to analyze (comma-separated): ";
            }
            System.out.print(columnPrompt);
            String columnInput = scanner.nextLine().trim();
            
            if (columnInput.isEmpty()) {
                System.out.println("No columns provided. Please try again.");
                continue;
            }

            String[] selectedColumns = columnInput.split(",");
            for (int i = 0; i < selectedColumns.length; i++) {
                selectedColumns[i] = selectedColumns[i].trim();
            }

            // Validate columns
            boolean validColumns = true;
            for (String col : selectedColumns) {
                if (!availableColumns.contains(col)) {
                    System.out.println("Error: Column '" + col + "' not found.");
                    validColumns = false;
                }
            }

            if (!validColumns) {
                System.out.println("Available columns: " + String.join(", ", availableColumns));
                continue;
            }

            // Validate two-column operations
            if ((operation.equals("correlation") || operation.equals("covariance") || operation.equals("regression")) 
                && selectedColumns.length < 2) {
                System.out.println("Error: " + operationName + " requires exactly 2 columns.");
                continue;
            }

            // Perform analysis
            try {
                Analyzer analyzer = AnalyzerFactory.createAnalyzer(operation);
                Map<String, Double> results = analyzer.analyze(dataset, selectedColumns);
                
                // Display results
                displayResults(operationName, selectedColumns, results);
                
                // Save to file
                appendResultsToFile(operationName, selectedColumns, results);
                System.out.println("\nResults appended to " + OUTPUT_FILE);
                
            } catch (MissingColumnException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }

    private static void commandLineMode(String[] args) {
        String operation = args[0];
        String[] columns = Arrays.copyOfRange(args, 1, args.length);

        if (!isValidOperation(operation)) {
            System.err.println("Error: Unknown operation '" + operation + "'");
            System.err.println("Valid operations are: " + String.join(", ", OPERATIONS));
            return;
        }

        if (columns.length == 0) {
            System.err.println("Usage: java com.toolkit.Main <operation> <column1> [<column2> ...]");
            System.err.println("Note: correlation, covariance, and regression require exactly 2 columns");
            return;
        }

        // Validate two-column operations
        if ((operation.equals("correlation") || operation.equals("covariance") || operation.equals("regression")) 
            && columns.length < 2) {
            System.err.println("Error: " + operation + " requires exactly 2 columns.");
            return;
        }

        try {
            Analyzer analyzer = AnalyzerFactory.createAnalyzer(operation);
            Map<String, Double> results = analyzer.analyze(dataset, columns);
            
            String operationName = getOperationName(operation);
            displayResults(operationName, columns, results);
            appendResultsToFile(operationName, columns, results);
            System.out.println("\nResults saved to " + OUTPUT_FILE);
            
        } catch (MissingColumnException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     DATA ANALYSIS TOOLKIT - SELECT OPERATION");
        System.out.println("=".repeat(50));
        System.out.println("1. Sum        - Calculate sum of values");
        System.out.println("2. Average    - Calculate average of values");
        System.out.println("3. Variance   - Calculate variance of values");
        System.out.println("4. Filter     - Count values above threshold");
        System.out.println("5. Correlation - Calculate correlation coefficient");
        System.out.println("6. Covariance  - Calculate covariance");
        System.out.println("7. Regression  - Calculate regression slope");
        System.out.println("8. Exit       - Exit the program");
        System.out.println("=".repeat(50));
    }

    private static void displayResults(String operationName, String[] columns, Map<String, Double> results) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  ANALYSIS RESULTS - " + operationName.toUpperCase());
        System.out.println("=".repeat(60));
        System.out.printf("%-25s | %-20s%n", "Column", operationName);
        System.out.println("-".repeat(60));
        
        results.forEach((key, value) -> {
            String column = key;
            // Handle special cases for two-column operations (contains " vs ")
            if (key.contains(" vs ")) {
                // For two-column ops, keep the full description
                column = key;
            } else {
                // For single-column ops, remove operation name suffix
                // Handle "Filtered Count" specially to avoid removing "Filter" from "Filtered"
                if (key.contains("Filtered Count")) {
                    column = key.replace(" Filtered Count", "");
                } else {
                    column = key.replace(" " + operationName, "");
                }
            }
            System.out.printf("%-25s | %20.4f%n", column, value);
        });
        
        System.out.println("=".repeat(60));
    }

    private static void appendResultsToFile(String operationName, String[] columns, Map<String, Double> results) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(OUTPUT_FILE, true))) {
            // Add timestamp and operation header
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            
            writer.println();
            writer.println("╔" + "═".repeat(78) + "╗");
            writer.println("║ " + String.format("%-76s", "OPERATION: " + operationName.toUpperCase() + " | " + now.format(formatter)) + " ║");
            writer.println("╚" + "═".repeat(78) + "╝");
            
            writer.println();
            writer.printf("%-30s | %-40s%n", "Column", operationName);
            writer.println("-".repeat(72));
            
            for (Map.Entry<String, Double> entry : results.entrySet()) {
                String column = entry.getKey();
                // Handle special cases for two-column operations
                if (!column.contains(" vs ")) {
                    // Handle "Filtered Count" specially to avoid removing "Filter" from "Filtered"
                    if (column.contains("Filtered Count")) {
                        column = column.replace(" Filtered Count", "");
                    } else {
                        column = column.replace(" " + operationName, "");
                    }
                }
                writer.printf("%-30s | %40.6f%n", column, entry.getValue());
            }
            
            writer.println();
            
        } catch (IOException e) {
            System.err.println("Error writing to output file '" + OUTPUT_FILE + "': " + e.getMessage());
        }
    }

    private static int getValidInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.print("Invalid choice. Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }

    private static boolean isValidOperation(String operation) {
        for (String op : OPERATIONS) {
            if (op.equalsIgnoreCase(operation)) {
                return true;
            }
        }
        return false;
    }

    private static String getOperationName(String operation) {
        for (int i = 0; i < OPERATIONS.length; i++) {
            if (OPERATIONS[i].equalsIgnoreCase(operation)) {
                return OPERATION_NAMES[i];
            }
        }
        return operation;
    }
}