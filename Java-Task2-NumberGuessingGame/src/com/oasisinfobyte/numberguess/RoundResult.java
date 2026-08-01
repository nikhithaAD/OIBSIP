package com.oasisinfobyte.numberguess;

/**
 * Immutable record of a single completed round, used to populate the
 * score history table shown in the UI.
 */
public class RoundResult {
    private final int roundNumber;
    private final boolean won;
    private final int attemptsTaken;
    private final int targetNumber;
    private final String difficultyLabel;

    public RoundResult(int roundNumber, boolean won, int attemptsTaken, int targetNumber, String difficultyLabel) {
        this.roundNumber = roundNumber;
        this.won = won;
        this.attemptsTaken = attemptsTaken;
        this.targetNumber = targetNumber;
        this.difficultyLabel = difficultyLabel;
    }

    public int getRoundNumber() { return roundNumber; }
    public boolean isWon() { return won; }
    public int getAttemptsTaken() { return attemptsTaken; }
    public int getTargetNumber() { return targetNumber; }
    public String getDifficultyLabel() { return difficultyLabel; }

    public String getSummaryLine() {
        if (won) {
            return "Round " + roundNumber + " (" + difficultyLabel + ") \u2014 guessed in " + attemptsTaken + " attempt" + (attemptsTaken == 1 ? "" : "s");
        } else {
            return "Round " + roundNumber + " (" + difficultyLabel + ") \u2014 lost, number was " + targetNumber;
        }
    }
}
