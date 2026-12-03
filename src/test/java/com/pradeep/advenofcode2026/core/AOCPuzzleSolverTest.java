package com.pradeep.advenofcode2026.core;

import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AOCPuzzleSolverTest {

    @Test
    void testConstructorForExample() {
        AOCPuzzleSolver puzzleExampleSolver = new AOCPuzzleSolver( "1",  true) {
            @Override
            public Object solvePuzzle(List<String> inputLines, int part) {
                return null;
            }
        };
        assertNotNull(puzzleExampleSolver);
    }

    @Test
    void testGetPuzzleInputEmptyForExamplePuzzle() {
        AOCPuzzleSolver puzzleExampleSolver = new AOCPuzzleSolver("1",  true) {
            @Override
            public Object solvePuzzle(List<String> inputLines, int part) {
                return null;
            }
        };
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
        AOCPuzzleSolver puzzleExampleSolver = new AOCPuzzleSolver("1", false) {
            @Override
            public Object solvePuzzle(List<String> inputLines, int part) {
                return null;
            }
        };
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
            public Object solvePuzzle(List<String> inputLines, int part) {
                if (part == 1) {
                    return "Part 1 Result";
                } else if (part == 2) {
                    return "Part 2 Result";
                }
                return null;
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
        AOCPuzzleSolver puzzleExampleSolver = new AOCPuzzleSolver("INVALID", true) {
            @Override
            public Object solvePuzzle(List<String> inputLines, int part) {
                return null;
            }
        };
        assertThrows(FileNotFoundException.class, puzzleExampleSolver::getPuzzleInput);
    }
}