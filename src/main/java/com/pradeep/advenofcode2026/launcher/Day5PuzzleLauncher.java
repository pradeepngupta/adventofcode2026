package com.pradeep.advenofcode2026.launcher;

public class Day5PuzzleLauncher {
    static void main(String[] ignoredArgs) {
        PuzzleLauncher puzzleLauncher;
        try {
            puzzleLauncher = new PuzzleLauncher("5", false);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        try {
            puzzleLauncher.launch(1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            puzzleLauncher.launch(2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
