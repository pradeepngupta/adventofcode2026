package com.pradeep.advenofcode2026.launcher;

public class Day2PuzzleLuncher {
    static void main(String[] ignoredArgs) {
        PuzzleLauncher puzzleLauncher = null;
        try {
            puzzleLauncher = new PuzzleLauncher("2", true);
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
