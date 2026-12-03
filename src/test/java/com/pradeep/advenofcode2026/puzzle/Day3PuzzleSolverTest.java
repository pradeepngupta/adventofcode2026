package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class Day3PuzzleSolverTest {

    @Test
    void solvePart2() {
        Day3PuzzleSolver solver = new Day3PuzzleSolver(true);
        String[] exampleInput = {
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#."
        };
        Object result = solver.solvePart2(List.of(exampleInput));
        assertNotNull(result);
        assertEquals(1, result);
    }

    @Test
    void solvePart1() {
        Day3PuzzleSolver solver = new Day3PuzzleSolver(true);
        String[] exampleInput = {
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#"
        };
        Object result = solver.solvePart1(List.of(exampleInput));
        assertNotNull(result);
        assertEquals(1, result);
    }
}