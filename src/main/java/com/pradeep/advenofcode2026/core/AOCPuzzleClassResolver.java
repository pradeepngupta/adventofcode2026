package com.pradeep.advenofcode2026.core;

import java.lang.reflect.InvocationTargetException;

public class AOCPuzzleClassResolver {

    public static final AOCPuzzleClassResolver AOC_PUZZLE_CLASS_RESOLVER = new AOCPuzzleClassResolver();

    private AOCPuzzleClassResolver() {

    }
    public static AOCPuzzleClassResolver getInstance() {
        return AOC_PUZZLE_CLASS_RESOLVER;
    }
    public String getPuzzleSolverClassName(String day) {
        // Construct the fully qualified class name based on the year and day
        return "com.pradeep.advenofcode2026.puzzle.Day" + day + "PuzzleSolver";
    }

    public AOCPuzzleSolver instantiatePuzzleSolver(String day, boolean isExample) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, ClassNotFoundException {
        String className = getPuzzleSolverClassName(day);
        Class<?> clazz = Class.forName(className);
        return (AOCPuzzleSolver) clazz.getDeclaredConstructor(boolean.class).newInstance(isExample);
    }
}
