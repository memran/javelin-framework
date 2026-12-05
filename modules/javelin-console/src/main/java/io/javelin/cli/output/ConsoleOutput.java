package io.javelin.cli.output;

import java.io.PrintWriter;
import java.util.Locale;

public final class ConsoleOutput {
    private static final boolean WINDOWS = System.getProperty("os.name", "")
            .toLowerCase(Locale.ROOT).contains("win");
    private static final String SUCCESS_PREFIX = WINDOWS ? "[OK] " : "✔ ";
    private static final String INFO_PREFIX = WINDOWS ? "[i] " : "ℹ ";
    private static final String ERROR_PREFIX = WINDOWS ? "[x] " : "✘ ";

    private final PrintWriter out;
    private final boolean ansi;

    public ConsoleOutput() {
        this(new PrintWriter(System.out, true), System.console() != null);
    }

    public ConsoleOutput(PrintWriter out, boolean ansi) {
        this.out = out;
        this.ansi = ansi;
    }

    public void success(String message) {
        line(color("32", SUCCESS_PREFIX) + message);
    }

    public void info(String message) {
        line(color("36", INFO_PREFIX) + message);
    }

    public void warn(String message) {
        line(color("33", "! ") + message);
    }

    public void error(String message) {
        line(color("31", ERROR_PREFIX) + message);
    }

    public void line(String message) {
        out.println(message);
    }

    private String color(String code, String text) {
        return ansi ? "\u001B[" + code + "m" + text + "\u001B[0m" : text;
    }
}
