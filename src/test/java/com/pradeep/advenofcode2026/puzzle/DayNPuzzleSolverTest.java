package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DayNPuzzleSolverTest {

    @Test
    void solvePart2() {
        DayNPuzzleSolver solver = new DayNPuzzleSolver(false);
        assertNull(solver.solvePart2(null));
    }

    @Test
    void solvePart1() {
        DayNPuzzleSolver solver = new DayNPuzzleSolver(true);
        assertNull(solver.solvePart1(null));
    }
}