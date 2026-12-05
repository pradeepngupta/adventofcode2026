package com.pradeep.advenofcode2026.puzzle;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class Day4PuzzleSolverTest {

    @Test
    void solvePart2() {
        Day4PuzzleSolver solver = new Day4PuzzleSolver(false);
        List<String> inputLines = List.of(
                """
                                rgbrgbrgbr
                                ?rv
                        """
        );
        Object actual = solver.solvePart2(inputLines);
        assertNotNull(actual);
        assertEquals(13, actual);

    }

    @Test
    void solvePart1() {
        Day4PuzzleSolver solver = new Day4PuzzleSolver(true);
        List<String> inputLines = Arrays.asList(
                "rgbrgbrgbr",
                "?rv"
        );
        Object actual = solver.solvePart1(inputLines);
        assertNotNull(actual);
        assertEquals(5, actual);
    }
}