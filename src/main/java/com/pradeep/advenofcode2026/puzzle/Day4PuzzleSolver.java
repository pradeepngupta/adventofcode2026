package com.pradeep.advenofcode2026.puzzle;

import com.pradeep.advenofcode2026.core.AOCPuzzleSolver;

import java.util.List;

public class Day4PuzzleSolver extends AOCPuzzleSolver {
    public Day4PuzzleSolver(boolean isExample) {
        super("4", isExample);
    }

    @Override
    protected Object solvePart2(List<String> inputLines) {
        // concatenate all lines into a single string
        // Removing the extra whitespace leaves you with this long barcode
        System.out.println("Input lines for part 2: " + inputLines);
        String combinedInput = String.join("", inputLines).replaceAll("\\s+", "");
        System.out.println("Combined input for part 2: " + combinedInput);
        int minInstruction = minInstruction(combinedInput);
        System.out.println("Min instruction for barcode " + combinedInput + " is: " + minInstruction);
        return minInstruction;
    }

    @Override
    protected Object solvePart1(List<String> inputLines) {
        int totalMinInstruction = 0;
        for (String line : inputLines) {
            int minInstruction = minInstruction(line.trim());
            System.out.println("Min instruction for barcode " + line + " is: " + minInstruction);
            totalMinInstruction += minInstruction;
        }
        System.out.println("Total min instruction for all barcodes: " + totalMinInstruction);
        return totalMinInstruction;
    }

    private int minInstruction(String barCode) {
        for (int instructionLength = 1; instructionLength <= barCode.length(); instructionLength++) {
            boolean matches = true;
            for (int offset = 0; offset < instructionLength; offset++) {
                char expectedChar = '?';
                for (int i = offset; i < barCode.length(); i += instructionLength) {
                    char originalChar = barCode.charAt(i);
                    if (originalChar != '?') {
                        if (expectedChar == '?') {
                            expectedChar = originalChar;
                        } else if (expectedChar != originalChar) {
                            // Conflict found: two different known colors in the same slot
                            matches = false;
                            break;
                        }
                    }
                }
                if (!matches) {
                    break;
                }

            }
            if (matches) {
                return instructionLength;
            }
        }
        return barCode.length(); // Fallback: if no shorter instruction length works, return the full length
    }

}
