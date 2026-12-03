package com.pradeep.advenofcode2026.core;

import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class AOCPuzzleLauncher {
    private final AOCPuzzleSolver AOC_PUZZLE_SOLVER;

    public AOCPuzzleLauncher(String day, boolean isExample) throws ClassNotFoundException, InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {
        AOC_PUZZLE_SOLVER = AOCPuzzleClassResolver.getInstance().instantiatePuzzleSolver(day, isExample);
    }

    public Object solvePuzzle(int part) throws FileNotFoundException {
        if (AOC_PUZZLE_SOLVER == null) {
            System.err.println("Puzzle solver is not initialized.");
            return null;
        }
        try {
            List<String> puzzleInput = AOC_PUZZLE_SOLVER.getPuzzleInput();
            return AOC_PUZZLE_SOLVER.solve(puzzleInput, part);
        } catch (Exception e) {
            System.err.println("Error solving puzzle: " + e.getMessage());
            throw e;
        }
    }
}
