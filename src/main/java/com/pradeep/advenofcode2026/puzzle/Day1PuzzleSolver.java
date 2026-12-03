package com.pradeep.advenofcode2026.puzzle;

import com.pradeep.advenofcode2026.core.AOCPuzzleSolver;

import java.util.List;
import java.util.Map;

public class Day1PuzzleSolver extends AOCPuzzleSolver {
    public Day1PuzzleSolver(boolean isExample) {
        super("1", isExample);
    }

    private Map<Long, Integer> getCountsMap(List<String> inputLines) {
        // Implementation for solving the Dusty Shed puzzle
        // Count the frequency of each ID
        Map<Long, Integer> counts = new java.util.HashMap<>();
        if(inputLines == null) inputLines = List.of(); // Handle null input gracefully

        for (String line : inputLines) {
            line = line.trim();
            if (!line.isEmpty()) {
                try {
                    long id = Long.parseLong(line);
                    counts.put(id, counts.getOrDefault(id, 0) + 1);
                } catch (NumberFormatException e) {
                    System.err.println("Invalid number format in input line: " + line);
                }
            }
        }
        return counts;
    }

    @Override
    protected Object solvePart2(List<String> inputLines) {
        Map<Long, Integer> counts = getCountsMap(inputLines);
        return getProductTTS(counts);
    }

    @Override
    protected Object solvePart1(List<String> inputLines) {
        Map<Long, Integer> counts = getCountsMap(inputLines);
        return getProductCGA(counts);
    }

    // searching for the contraptions, gizmos, and apparatuses
    private long getProductCGA(Map<Long, Integer> counts) {
        if(counts == null) counts= Map.of(); // Handle null input gracefully
        // Sort entries by frequency descending, take the top 3, and multiply
        return counts.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    //looking for the remaining three types of things they need: thingamabobs, thingamajigs, and screws
    private long getProductTTS(Map<Long, Integer> counts) {
        if(counts == null) counts= Map.of(); // Handle null input gracefully
        // Sort entries by frequency ascending, take the bottom 3, and multiply
        return counts.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

}
