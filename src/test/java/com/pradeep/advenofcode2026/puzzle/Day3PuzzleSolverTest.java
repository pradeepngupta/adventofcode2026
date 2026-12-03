package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class Day3PuzzleSolverTest {

    @Test
    void solvePart2() throws FileNotFoundException {
        Day3PuzzleSolver solver = new Day3PuzzleSolver(true);
        Object result = solver.solvePart2(solver.getPuzzleInput());
        assertNull(result);
    }

    @Test
    void solvePart1() throws FileNotFoundException {
        Day3PuzzleSolver solver = new Day3PuzzleSolver(true);
        Object result = solver.solvePart1(solver.getPuzzleInput());
        assertNull(result);
    }
}