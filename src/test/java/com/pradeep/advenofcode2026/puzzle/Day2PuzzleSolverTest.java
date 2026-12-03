package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class Day2PuzzleSolverTest {

    @Test
    void solvePart2() {
        Day2PuzzleSolver day2PuzzleSolver = new Day2PuzzleSolver(true);
        String[] exampleInput = {
                "obvvr"
        };
        Object actual = day2PuzzleSolver.solvePart2(Arrays.asList(exampleInput));
        assertNotNull(actual);
        assertEquals(25L, actual);
    }

    @Test
    void solvePart1() {
        Day2PuzzleSolver day2PuzzleSolver = new Day2PuzzleSolver(false);
        String[] exampleInput = {
                "obvvr"
        };
        Object actual = day2PuzzleSolver.solvePart1(Arrays.asList(exampleInput));
        assertNotNull(actual);
        assertEquals(12L, actual);
    }
}