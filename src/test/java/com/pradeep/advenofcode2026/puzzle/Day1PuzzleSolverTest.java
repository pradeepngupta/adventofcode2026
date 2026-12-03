package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Day1PuzzleSolverTest {

    @Test
    void solvePuzzle() {
        Day1PuzzleSolver solver = new Day1PuzzleSolver(false);
        assertNotNull(solver, "Day1PuzzleSolver should be instantiated successfully.");
        Object resultPart1 = solver.solvePuzzle(null, 1);
        assertNull(resultPart1, "Expected null result for Part 1 as the method is not implemented.");
        Object resultPart2 = solver.solvePuzzle(null, 2);
        assertNull(resultPart2, "Expected null result for Part 2 as the method is not implemented.");
    }
}