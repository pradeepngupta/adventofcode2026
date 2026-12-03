package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

class Day4PuzzleSolverTest {

    @Test
    void solvePart2() {
        Day4PuzzleSolver solver = new Day4PuzzleSolver(false);
        assertNull(solver.solvePart2(null));
    }

    @Test
    void solvePart1() {
        Day4PuzzleSolver solver = new Day4PuzzleSolver(true);
        assertNull(solver.solvePart1(null));
    }
}