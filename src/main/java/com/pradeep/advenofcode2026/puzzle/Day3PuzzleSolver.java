package com.pradeep.advenofcode2026.puzzle;

import com.pradeep.advenofcode2026.core.AOCPuzzleSolver;

import java.util.ArrayList;
import java.util.List;

public class Day3PuzzleSolver extends AOCPuzzleSolver {
    public Day3PuzzleSolver(boolean isExample) {
        super("3", isExample);
    }

    record Point(int r, int c) {}

    @Override
    protected Object solvePart2(List<String> inputLines) {
        int rows = inputLines.size();
        int cols = inputLines.getFirst().length();
        char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            grid[i] = inputLines.get(i).toCharArray();
        }
        int squareCount = countAllSquares(grid, rows, cols);
        System.out.println(squareCount);
        return squareCount;
    }

    private int countAllSquares(char[][] grid, int rows, int cols) {
        // 1. Collect coordinates of all trees
        List<Point> trees = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '#') {
                    trees.add(new Point(r, c));
                }
            }
        }

        int count = 0;
        int n = trees.size();

        // 2. Pick every ordered pair of distinct trees (A and B) as a directed side
        for (int i = 0; i < n; i++) {
            Point a = trees.get(i);
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                Point b = trees.get(j);

                // Vector from A to B
                int dr = b.r - a.r;
                int dc = b.c - a.c;

                // Rotate vector 90 degrees clockwise to find the other two corners C and D
                // Vector perpendicular to (dr, dc) is (dc, -dr)
                int r3 = b.r + dc;
                int c3 = b.c - dr;

                int r4 = a.r + dc;
                int c4 = a.c - dr;

                // 3. Check if C and D are within bounds and contain trees
                if (isTree(grid, rows, cols, r3, c3) && isTree(grid, rows, cols, r4, c4)) {
                    count++;
                }
            }
        }

        // Each square has 4 directed edges, so every valid square is counted 4 times
        return count / 4;
    }

    private boolean isTree(char[][] grid, int rows, int cols, int r3, int c3) {
        return r3 >= 0 && r3 < rows && c3 >= 0 && c3 < cols && grid[r3][c3] == '#';
    }

    @Override
    protected Object solvePart1(List<String> inputLines) {
        int rows = inputLines.size();
        int cols = inputLines.getFirst().length();
        char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            grid[i] = inputLines.get(i).toCharArray();
        }
        int squareCount = countTreeSquares(grid, rows, cols);
        System.out.println(squareCount);
        return squareCount;
    }

    private int countTreeSquares(char[][] grid, int rows, int cols) {
        int count = 0;

        // Iterate through every cell as a potential top-left corner
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // Only proceed if the top-left corner has a tree
                if (grid[r][c] == '#') {
                    // Check all possible square side lengths (d >= 1)
                    for (int d = 1; r + d < rows && c + d < cols; d++) {
                        // Check the other three corners: top-right, bottom-left, bottom-right
                        if (grid[r][c + d] == '#' &&
                                grid[r + d][c] == '#' &&
                                grid[r + d][c + d] == '#') {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
}
