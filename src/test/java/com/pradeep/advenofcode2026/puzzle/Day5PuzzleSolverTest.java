package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class Day5PuzzleSolverTest {

    @Test
    void solvePart2() {
        Day5PuzzleSolver solver = new Day5PuzzleSolver(false);
        String puzzleInput = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        Object actual = solver.solvePart2(Collections.singletonList(puzzleInput));
        assertNotNull(actual);
        assertEquals(35332647L, actual);
    }

    @Test
    void solvePart1() {
        Day5PuzzleSolver solver = new Day5PuzzleSolver(true);
        String puzzleInput = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        Object actual = solver.solvePart1(Collections.singletonList(puzzleInput));
        assertNotNull(actual);
        assertEquals(4268, actual);
    }
}