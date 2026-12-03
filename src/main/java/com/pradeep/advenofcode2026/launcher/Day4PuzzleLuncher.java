package com.pradeep.advenofcode2026.launcher;

public class Day4PuzzleLuncher {
    static void main(String[] ignoredArgs) {
        PuzzleLauncher puzzleLauncher;
        try {
            puzzleLauncher = new PuzzleLauncher("4", false);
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
