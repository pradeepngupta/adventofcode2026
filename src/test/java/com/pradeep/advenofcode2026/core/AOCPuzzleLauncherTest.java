package com.pradeep.advenofcode2026.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AOCPuzzleLauncherTest {

    @Test
    void testLauncherInitialization() throws Exception {
        AOCPuzzleLauncher launcher = new AOCPuzzleLauncher("1", false);
        assertNotNull(launcher, "Launcher should be initialized successfully.");
    }

    @Test
    void testLauncherInitializationForInvalidDay() {
        assertThrows(ClassNotFoundException.class, () -> new AOCPuzzleLauncher("INVALID", false), "Expected ClassNotFoundException for invalid day.");
    }

    @Test
    void testSolvePuzzle() {
        AOCPuzzleClassResolver mockClassResolver = mock(AOCPuzzleClassResolver.class);
        AOCPuzzleSolver mockSolver = mock(AOCPuzzleSolver.class);
        when(mockSolver.solve(anyList(), eq(1))).thenReturn(42L); // Mocking the solvePuzzle method for part 1
        when(mockSolver.solve(anyList(), eq(2))).thenReturn(67L); // Mocking the solvePuzzle method for part 2

        try (MockedStatic<AOCPuzzleClassResolver> aocPuzzleClassResolverMockedStatic = mockStatic(AOCPuzzleClassResolver.class)) {
            aocPuzzleClassResolverMockedStatic.when(AOCPuzzleClassResolver::getInstance).thenReturn(mockClassResolver);
            when(mockClassResolver.instantiatePuzzleSolver("Example", false)).thenReturn(mockSolver);

            AOCPuzzleLauncher launcher = new AOCPuzzleLauncher("Example", false);
            Object result = launcher.solvePuzzle(1);
            assertNotNull(result, "Result for Part 1 should not be null.");
            assertEquals(42L, result, "Expected result for Part 1 is 42.");

            Object result2 = launcher.solvePuzzle(2);
            assertNotNull(result2, "Result for Part 2 should not be null.");
            assertEquals(67L, result2, "Expected result for Part 2 is 67.");
        } catch (Exception e) {
            fail("Solving Part 1 failed with exception: " + e.getMessage());
        }
    }
}