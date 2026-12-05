package com.pradeep.advenofcode2026.puzzle;

import com.pradeep.advenofcode2026.core.AOCPuzzleSolver;

import java.math.BigInteger;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day5PuzzleSolver extends AOCPuzzleSolver {

    public static final int MAX_PRESSES = 3;
    private static final BigInteger MAX_VALUE = new BigInteger("9999");

    public Day5PuzzleSolver(boolean isExample) {
        super("5", isExample);
    }

    @Override
    protected Object solvePart2(List<String> inputLines) {
        //input will be a single line of buttons
        // so first we need to parse the remote buttons
        // then we need to the sum of every number reachable in at most three button presses
        // ...
        String buttonLine = inputLines.getFirst();
        List<String> buttons = parseButtons(buttonLine);
        Set<BigInteger> reachable = findAllReachableNumbers(buttons);
        long sum = reachable.stream()
                .mapToLong(BigInteger::longValue)
                .sum();

        System.out.println("Distinct numbers reached: " + reachable.size());
        System.out.println("Total sum: " + sum);
        return sum;
    }

    private Set<BigInteger> findAllReachableNumbers(List<String> buttons) {
        Set<BigInteger> visited = new HashSet<>();
        Queue<BigInteger> queue = new ArrayDeque<>();

        visited.add(BigInteger.ZERO);
        queue.add(BigInteger.ZERO);

        while (!queue.isEmpty()) {
            BigInteger current = queue.poll();
            for (String button : buttons) {
                BigInteger next = applyButton(current, button);
                if(next.compareTo(MAX_VALUE) > 0) {
                    next = current;
                }
                if (visited.add(next)) {
                    queue.add(next);
                }
            }
        }
        return visited;
    }

    @Override
    protected Object solvePart1(List<String> inputLines) {
        //input will be a single line of buttons
        // so first we need to parse the remote buttons
        // then we need to the sum of every number reachable in at most three button presses
        // ...
        String buttonLine = inputLines.getFirst();
        List<String> buttons = parseButtons(buttonLine);
        Set<BigInteger> reachable = findReachableNumbers(buttons);
        BigInteger sum = reachable.stream()
                .reduce(BigInteger.ZERO, BigInteger::add);

        System.out.println("Distinct numbers reached: " + reachable.size());
        System.out.println("Total sum: " + sum);
        return sum.intValue();
    }

    private Set<BigInteger> findReachableNumbers(List<String> buttons) {
        Set<BigInteger> visited = new HashSet<>();
        Set<BigInteger> currentLevel = new HashSet<>();

        visited.add(BigInteger.ZERO);
        currentLevel.add(BigInteger.ZERO);

        for (int step = 0; step < Day5PuzzleSolver.MAX_PRESSES; step++) {
            Set<BigInteger> nextLevel = new HashSet<>();
            for (BigInteger value : currentLevel) {
                for (String button : buttons) {
                    BigInteger nextVal = applyButton(value, button);
                    visited.add(nextVal);
                    nextLevel.add(nextVal);
                }
            }
            currentLevel = nextLevel;
        }
        return visited;
    }

    private BigInteger applyButton(BigInteger value, String button) {
        if (button.equals("oct")) {
            // Convert to base-8 string, then parse back as base-10
            return new BigInteger(value.toString(8));
        }
        if (button.equals("bksp")) {
            String s = value.toString();
            return s.length() <= 1 ? BigInteger.ZERO : new BigInteger(s.substring(0, s.length() - 1));
        }
        if (button.startsWith("*")) {
            BigInteger factor = new BigInteger(button.substring(1));
            return value.multiply(factor);
        }
        if (button.startsWith("/")) {
            BigInteger divisor = new BigInteger(button.substring(1));
            return value.divide(divisor); // BigInteger.divide floors for positive integers
        }
        if (button.contains("->")) {
            String[] parts = button.split("->");
            String replaced = value.toString().replace(parts[0], parts[1]);
            return replaced.isEmpty() ? BigInteger.ZERO : new BigInteger(replaced);
        }
        // Default [A]: append A (or replace 0 with A)
        if (value.equals(BigInteger.ZERO)) {
            return new BigInteger(button);
        }
        return new BigInteger(value + button);
    }

    private List<String> parseButtons(String buttonLine) {
        List<String> buttons = new ArrayList<>();
        Matcher matcher = Pattern.compile("\\[(.*?)]").matcher(buttonLine);
        while (matcher.find()) {
            buttons.add(matcher.group(1).trim());
        }
        return buttons;
    }


}
