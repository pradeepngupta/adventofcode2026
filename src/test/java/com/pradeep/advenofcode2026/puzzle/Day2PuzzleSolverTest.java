package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class Day2PuzzleSolverTest {

    @Test
    void solvePart2() throws FileNotFoundException {
        Day2PuzzleSolver day2PuzzleSolver = new Day2PuzzleSolver(true);
        assertNull(day2PuzzleSolver.solvePart2(day2PuzzleSolver.getPuzzleInput()));
    }

    @Test
    void solvePart1() throws FileNotFoundException {
        Day2PuzzleSolver day2PuzzleSolver = new Day2PuzzleSolver(false);
        assertNull(day2PuzzleSolver.solvePart1(day2PuzzleSolver.getPuzzleInput()));
    }
}