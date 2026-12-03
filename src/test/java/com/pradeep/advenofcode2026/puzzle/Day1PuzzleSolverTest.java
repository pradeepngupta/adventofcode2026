package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class Day1PuzzleSolverTest {

    @Test
    void solvePuzzleWithNullInput() {
        Day1PuzzleSolver solver = new Day1PuzzleSolver(false);
        assertNotNull(solver, "Day1PuzzleSolver should be instantiated successfully.");
        Object resultPart1 = solver.solvePuzzle(null, 1);
        assertNotNull(resultPart1, "Expected null result for Part 1 as the method is not implemented.");
        Object resultPart2 = solver.solvePuzzle(null, 2);
        assertNotNull(resultPart2, "Expected null result for Part 2 as the method is not implemented.");
    }

    @Test
    void solvePuzzleWithExampleInput() {
        Day1PuzzleSolver solver = new Day1PuzzleSolver(false);
        assertNotNull(solver, "Day1PuzzleSolver should be instantiated successfully.");

        List<String> exampleInput = List.of("57"
                , "57"
                , "55"
                , "57"
                , "76"
                , "78"
                , "57"
                , "45"
                , "43"
                , "78"
                , "43"
                , "76"
                , "43"
                , "78"
                , "57"
                , "45"
                , "57"
                , "76"
                , "43"
                , "43"
                , "76");
        Object resultPart1 = solver.solvePuzzle(exampleInput, 1);
        assertNotNull(resultPart1, "Expected result for Part 1.");
        assertEquals(57L * 43L * 76L, resultPart1, "Expected product of top 3 most frequent IDs for Part 1.");
        Object resultPart2 = solver.solvePuzzle(exampleInput, 2);
        assertNotNull(resultPart2, "Expected result for Part 2.");
        assertEquals(45L * 78L * 55L, resultPart2, "Expected product of top 3 most frequent IDs for Part 2.");
    }
}