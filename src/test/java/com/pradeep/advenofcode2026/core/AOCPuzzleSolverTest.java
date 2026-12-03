package com.pradeep.advenofcode2026.core;

import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AOCPuzzleSolverTest {

    @Test
    void testConstructorForExample() {
        AOCPuzzleSolver puzzleExampleSolver = createAocPuzzleSolver();
        assertNotNull(puzzleExampleSolver);
    }

    private AOCPuzzleSolver createAocPuzzleSolver(String day, boolean isExample) {
        return new AOCPuzzleSolver( day,  isExample) {

            @Override
            protected Object solvePart2(List<String> inputLines) {
                return null;
            }

            @Override
            protected Object solvePart1(List<String> inputLines) {
                return null;
            }
        };
    }

    private AOCPuzzleSolver createAocPuzzleSolver() {
        return createAocPuzzleSolver("1", true);
    }

    @Test
    void testGetPuzzleInputEmptyForExamplePuzzle() {
        AOCPuzzleSolver puzzleExampleSolver = createAocPuzzleSolver();
        try {
            List<String> inputLines = puzzleExampleSolver.getPuzzleInput();
            assertNotNull(inputLines);
            assertTrue(inputLines.isEmpty());
        } catch (Exception e) {
            fail("Exception thrown while getting puzzle input: " + e.getMessage());
        }
    }

    @Test
    void testGetPuzzleInputNotEmptyForInputPuzzle() {
        AOCPuzzleSolver puzzleExampleSolver = createAocPuzzleSolver("1", false);
        try {
            List<String> inputLines = puzzleExampleSolver.getPuzzleInput();
            assertNotNull(inputLines);
            assertFalse(inputLines.isEmpty());
            assertEquals(2, inputLines.size());
            assertEquals("VALID", inputLines.get(0));
            assertEquals("INPUT", inputLines.get(1));
        } catch (Exception e) {
            fail("Exception thrown while getting puzzle input: " + e.getMessage());
        }
    }

    @Test
    void testSolvePuzzle() {
        AOCPuzzleSolver puzzleExampleSolver = new AOCPuzzleSolver("1", false) {

            @Override
            protected Object solvePart2(List<String> inputLines) {
                return "Part 2 Result";
            }

            @Override
            protected Object solvePart1(List<String> inputLines) {
                return "Part 1 Result";
            }
        };
        try {
            Object result = puzzleExampleSolver.solve(new ArrayList<>(List.of("123")), 1);
            assertEquals("Part 1 Result", result);

            Object result2 = puzzleExampleSolver.solve(new ArrayList<>(List.of("456")), 2);
            assertEquals("Part 2 Result", result2);
        } catch (Exception e) {
            fail("Exception thrown while solving puzzle: " + e.getMessage());
        }
    }

    @Test
    void testGetPuzzleInputEmptyForNoExistingPuzzle() {
        AOCPuzzleSolver puzzleExampleSolver = createAocPuzzleSolver("INVALID", true);
        assertThrows(FileNotFoundException.class, puzzleExampleSolver::getPuzzleInput);
    }
}