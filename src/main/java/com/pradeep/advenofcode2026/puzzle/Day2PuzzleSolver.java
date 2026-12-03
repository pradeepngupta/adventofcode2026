package com.pradeep.advenofcode2026.puzzle;

import com.pradeep.advenofcode2026.core.AOCPuzzleSolver;

import java.util.List;

public class Day2PuzzleSolver extends AOCPuzzleSolver {
    public Day2PuzzleSolver(boolean isExample) {
        super("2", isExample);
    }

    @Override
    protected Object solvePart2(List<String> inputLines) {
        String line = inputLines.getFirst(); // Assuming the input is a single line of moves
        String rearranged = rearrangeRepeatedStringWithFarthestDistanceTraveled(line);
        System.out.println("Rearranged line for part 2: " + rearranged);
        return travelAndCalculateDistance(rearranged, 1);
    }

    @Override
    protected Object solvePart1(List<String> inputLines) {
        String line = inputLines.getFirst(); // Assuming the input is a single line of moves
        return travelAndCalculateDistance(line, 0);
    }

    String repeatedString = "roygbv";

    private String rearrangeRepeatedStringWithFarthestDistanceTraveled(String line) {
        // robot start with red ('r') Waypoint.
        // So, we will rearrange the repeatedString to start with 'r' and arrange all 'r' (s) first,
        // then 'v' (violet) is the farthest, so arrange all 'v' (s).
        // Then 'b' (blue) is the next farthest, so arrange all 'b' (s).
        // Then 'g' (green) is the next farthest, so arrange all 'g' (s).
        // Then 'y' (yellow) is the next farthest, so arrange all 'y' (s).
        // Then 'o' (orange) is the next farthest, so arrange all 'o' (s).
        // So, the rearranged line will be "....".
        StringBuilder rearranged = new StringBuilder();
        for (char color : new char[]{'r', 'v', 'b', 'g', 'y', 'o'}) {
            for (char move : line.toCharArray()) {
                if (move == color) {
                    rearranged.append(move);
                }
            }
        }
        return rearranged.toString();
    }

    private long travelAndCalculateDistance(String line, int startingPosition) {
        int distanceTraveled = 0;
        int currentPosition = startingPosition;

        // input will be in one line only, so we can just read the first line and ignore the rest
        char[] moves = line.toCharArray();
        for (char move : moves) {
//            System.out.println("Current Position: " + currentPosition + ", Move: " + move);
            // Calculate distance based on the move
            // the traveler will travel in the String repeatedString, and the distance will be calculated based on the position of the move in the repeatedString
            if (currentPosition >= repeatedString.length()) {
                repeatedString += repeatedString; // Repeat the string to ensure it is long enough
            }
            int movePosition = repeatedString.indexOf(move, currentPosition);
            while (movePosition == -1 && currentPosition < repeatedString.length()) {
                // If the move is not found in the remaining part of the string, repeat the string and search again
                repeatedString += repeatedString;
                movePosition = repeatedString.indexOf(move, currentPosition);
            }
//            System.out.println("Move Position: " + movePosition + ", repeatedString: " + repeatedString);
            if (movePosition != -1) {
                distanceTraveled += (movePosition - currentPosition + 1); // +1 because we want to count the move itself as well
                currentPosition = distanceTraveled + 1; // Move to the next position after the move
//                System.out.println("Distance Traveled: " + distanceTraveled + ", Current Position: " + currentPosition);
            }
        }
        System.out.println("Total Distance Traveled: " + distanceTraveled);
        return distanceTraveled;
    }
}
