package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

class Day5PuzzleSolverTest {

    @Test
    void solvePart2() {
        Day5PuzzleSolver solver = new Day5PuzzleSolver(false);
        assertNull(solver.solvePart2(null));
    }

    @Test
    void solvePart1() {
        Day5PuzzleSolver solver = new Day5PuzzleSolver(true);
        assertNull(solver.solvePart1(null));
    }
}