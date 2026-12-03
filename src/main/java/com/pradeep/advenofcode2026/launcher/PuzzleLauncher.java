package com.pradeep.advenofcode2026.launcher;

import com.pradeep.advenofcode2026.core.AOCPuzzleLauncher;

import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;

public class PuzzleLauncher {
    private final AOCPuzzleLauncher launcher;

    public PuzzleLauncher(String day, boolean isExample) throws ClassNotFoundException, InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {
        launcher = new AOCPuzzleLauncher(day, isExample);
    }

    public void launch(int partNum) throws FileNotFoundException {
        Object solution = launcher.solvePuzzle(partNum);
        System.out.println("Result for Part " + partNum + ": " + solution);
    }
}
