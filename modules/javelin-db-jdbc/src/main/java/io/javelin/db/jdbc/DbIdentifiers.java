package io.javelin.db.jdbc;

import java.util.Objects;

/** Validates table and column identifiers so they are safe to inline into SQL. */
public final class DbIdentifiers {
    private DbIdentifiers() {
    }

    public static String table(String table) {
        Objects.requireNonNull(table, "table");
        if (!isQualified(table, false)) {
            throw new IllegalArgumentException("Invalid table name: " + table);
        }
        return table;
    }

    public static String column(String column) {
        Objects.requireNonNull(column, "column");
        if (!isQualified(column, true)) {
            throw new IllegalArgumentException("Invalid column name: " + column);
        }
        return column;
    }

    private static boolean isQualified(String value, boolean allowStar) {
        String text = value.trim();
        if (text.isEmpty()) {
            return false;
        }
        if (allowStar && "*".equals(text)) {
            return true;
        }
        String[] parts = text.split("\\.", -1);
        if (parts.length > 2) {
            return false;
        }
        for (String part : parts) {
            if (allowStar && "*".equals(part)) {
                continue;
            }
            if (!part.matches("[A-Za-z_][A-Za-z0-9_]*")) {
                return false;
            }
        }
        return true;
    }
}
