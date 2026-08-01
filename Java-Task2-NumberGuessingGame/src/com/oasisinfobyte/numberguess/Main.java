package com.oasisinfobyte.numberguess;

import javax.swing.*;

/**
 * Application entry point.
 * OASIS INFOBYTE - OIBSIP - Java Development Track
 * Task 2: Number Guessing Game
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Fall back to default look and feel if system L&F is unavailable.
            }
            new LoginScreen().setVisible(true);
        });
    }
}
