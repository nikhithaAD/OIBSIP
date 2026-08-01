package com.oasisinfobyte.numberguess;

import java.util.Random;

/**
 * Core game logic for the Number Guessing Game.
 * Handles random number generation, guess evaluation, and attempt tracking.
 * Kept fully separate from the UI layer so the logic can be tested or
 * reused independently of Swing.
 */
public class GameEngine {

    public enum Difficulty {
        EASY("Easy", 1, 50, 10),
        MEDIUM("Medium", 1, 100, 7),
        HARD("Hard", 1, 200, 5);

        private final String label;
        private final int min;
        private final int max;
        private final int maxAttempts;

        Difficulty(String label, int min, int max, int maxAttempts) {
            this.label = label;
            this.min = min;
            this.max = max;
            this.maxAttempts = maxAttempts;
        }

        public String getLabel() { return label; }
        public int getMin() { return min; }
        public int getMax() { return max; }
        public int getMaxAttempts() { return maxAttempts; }
    }

    public enum GuessResult { TOO_HIGH, TOO_LOW, CORRECT }

    private final Random random = new Random();
    private Difficulty difficulty;
    private int targetNumber;
    private int attemptsUsed;

    public GameEngine() {
        this.difficulty = Difficulty.MEDIUM;
        startNewRound(difficulty);
    }

    /** Starts a new round: picks a fresh random number and resets attempts. */
    public void startNewRound(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.targetNumber = difficulty.getMin() + random.nextInt(difficulty.getMax() - difficulty.getMin() + 1);
        this.attemptsUsed = 0;
    }

    /** Evaluates a guess, incrementing the attempt counter. */
    public GuessResult evaluateGuess(int guess) {
        attemptsUsed++;
        if (guess < targetNumber) return GuessResult.TOO_LOW;
        if (guess > targetNumber) return GuessResult.TOO_HIGH;
        return GuessResult.CORRECT;
    }

    public boolean isOutOfAttempts() {
        return attemptsUsed >= difficulty.getMaxAttempts();
    }

    public int getAttemptsUsed() { return attemptsUsed; }
    public int getAttemptsRemaining() { return difficulty.getMaxAttempts() - attemptsUsed; }
    public int getTargetNumber() { return targetNumber; }
    public Difficulty getDifficulty() { return difficulty; }
}
