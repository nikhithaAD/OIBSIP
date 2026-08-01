package com.oasisinfobyte.atm;

/**
 * Small helper for a clean, branded console appearance: colored text and
 * box-drawing borders. Falls back gracefully — if a terminal doesn't
 * support ANSI colors, the escape codes are simply invisible/ignored on
 * most modern terminals (Windows Terminal, VS Code, IntelliJ all support them).
 */
public final class ConsoleUI {

    public static final String RESET   = "\u001B[0m";
    public static final String BOLD    = "\u001B[1m";
    public static final String GOLD    = "\u001B[38;5;214m";
    public static final String CYAN    = "\u001B[38;5;44m";
    public static final String GREEN   = "\u001B[38;5;78m";
    public static final String RED     = "\u001B[38;5;203m";
    public static final String GREY    = "\u001B[38;5;245m";
    public static final String WHITE   = "\u001B[97m";

    private static final int WIDTH = 62;

    private ConsoleUI() {}

    public static void printBanner() {
        line();
        System.out.println(GOLD + BOLD + center("OASIS INFOBYTE") + RESET);
        System.out.println(CYAN + center("ATM Interface  \u2022  Java Development Track") + RESET);
        line();
    }

    public static void line() {
        System.out.println(GREY + "=".repeat(WIDTH) + RESET);
    }

    public static void thinLine() {
        System.out.println(GREY + "-".repeat(WIDTH) + RESET);
    }

    public static void title(String text) {
        line();
        System.out.println(BOLD + WHITE + center(text) + RESET);
        line();
    }

    public static void success(String text) {
        System.out.println(GREEN + "\u2713 " + text + RESET);
    }

    public static void error(String text) {
        System.out.println(RED + "\u2717 " + text + RESET);
    }

    public static void info(String text) {
        System.out.println(CYAN + "\u2139 " + text + RESET);
    }

    public static String center(String text) {
        int pad = (WIDTH - text.length()) / 2;
        if (pad < 0) pad = 0;
        return " ".repeat(pad) + text;
    }
}
