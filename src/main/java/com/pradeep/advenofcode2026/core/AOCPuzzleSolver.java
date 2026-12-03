package com.pradeep.advenofcode2026.core;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public abstract class AOCPuzzleSolver {
    String inputFileName;

    public AOCPuzzleSolver(String day, boolean isExample) {
        // This constructor can be used to initialize the retriever with specific parameters
        System.out.println("Initializing puzzle input retriever for Day: " + day + " Puzzle");
        // This will locate the puzzle input resource for that day.
        // There are two resources per day - example resource and actual input resource.
        // The example resource is used for testing and the actual input resource is used for the final solution.
        // The puzzle input resource is located in the classpath under the path /day{day}/{puzzleName}-{input/example}.txt.
        // For example, for year 2026 and day 1 and puzzle "dustyshed", the resource path would be /2026/day1/dustyshed-example.txt.
        inputFileName = "/day" + day + "/" + "input.txt";
        if(isExample) {
            inputFileName = "/day" + day + "/" + "example.txt";
        }
        System.out.println("Using input resource for puzzle day " + day + ": " + inputFileName);
    }

    public List<String> getPuzzleInput() throws FileNotFoundException {
        // Implementation for retrieving puzzle input
        InputStream stream = this.getClass().getResourceAsStream(inputFileName);
        if (stream == null) {
            System.err.println("Input resource not found: " + inputFileName);
            throw new FileNotFoundException("Input resource not found: " + inputFileName);
        }
        // Here you can read the input stream and process it as needed for the puzzle.
        // For example, you can read the lines from the input stream and pass them to the puzzle solution class.
        List<String> inputLines = new ArrayList<>();
        System.out.println("Reading puzzle input from resource: " + inputFileName);
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
            String line;
            // System.out.println("line = reader.readLine()"); // Debugging line to check if reading starts
            while((line = reader.readLine()) != null) {
                inputLines.add(line);
//                System.out.println("Read line: " + line); // Debugging line to print each read line
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return inputLines;
    }

    public Object solve(List<String> inputLines, int part) {
        if(inputLines == null || inputLines.isEmpty()) {
            System.err.println("Input lines are empty or null.");
            throw new IllegalArgumentException("Input lines are empty or null.");
        }
        List<String> stringList = List.copyOf(inputLines);
        long startTime = System.currentTimeMillis();
        Object result = solvePuzzle(stringList, part);
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken to solve puzzle: " + (endTime - startTime) + " ms");
        return result;
    }

    public Object solvePuzzle(List<String> inputLines, int part) {
        if (part == 1) {
           return solvePart1(inputLines);
       } else if (part == 2) {
           return solvePart2(inputLines);
       } else {
           System.err.println("Invalid part number: " + part);
           throw new IllegalArgumentException("Invalid part number: " + part);
       }
    }

    protected abstract Object solvePart2(List<String> inputLines);

    protected abstract Object solvePart1(List<String> inputLines);
}
