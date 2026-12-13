package io.javelin.support;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Strict RFC-4180 CSV parsing and rendering: quoted fields, escaped quotes
 * ({@code ""}), commas and line breaks inside quotes, and CRLF or LF endings.
 * Malformed input fails fast instead of guessing. Blank lines parse as a
 * single empty field; filter them out when that is not what you want.
 */
public final class Csv {
    private Csv() {
    }

    public static List<List<String>> parse(String csv) {
        Objects.requireNonNull(csv, "csv");
        List<List<String>> rows = new ArrayList<>();
        List<String> current = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;
        int index = 0;
        while (index < csv.length()) {
            char value = csv.charAt(index);
            if (inQuotes) {
                if (value == '"') {
                    if (index + 1 < csv.length() && csv.charAt(index + 1) == '"') {
                        field.append('"');
                        index += 2;
                    } else {
                        inQuotes = false;
                        index++;
                    }
                } else {
                    field.append(value);
                    index++;
                }
            } else if (value == '"') {
                if (!field.isEmpty()) {
                    throw new IllegalArgumentException("Unexpected quote at index " + index);
                }
                inQuotes = true;
                index++;
            } else if (value == ',') {
                current.add(field.toString());
                field.setLength(0);
                index++;
            } else if (value == '\r' || value == '\n') {
                current.add(field.toString());
                field.setLength(0);
                rows.add(List.copyOf(current));
                current = new ArrayList<>();
                if (value == '\r' && index + 1 < csv.length() && csv.charAt(index + 1) == '\n') {
                    index += 2;
                } else {
                    index++;
                }
            } else {
                field.append(value);
                index++;
            }
        }
        if (inQuotes) {
            throw new IllegalArgumentException("Unterminated quoted field");
        }
        if (!current.isEmpty() || !field.isEmpty()) {
            current.add(field.toString());
            rows.add(List.copyOf(current));
        }
        return List.copyOf(rows);
    }

    public static List<List<String>> read(Path file) {
        Objects.requireNonNull(file, "file");
        try {
            return parse(Files.readString(file, StandardCharsets.UTF_8));
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read CSV file: " + file, exception);
        }
    }

    /**
     * Parses using the first row as headers. Short rows get {@code ""} for
     * missing columns; extra values and duplicate headers fail fast, since
     * both usually mean a misaligned file.
     */
    public static List<Map<String, String>> parseWithHeader(String csv) {
        List<List<String>> rows = parse(csv);
        if (rows.isEmpty()) {
            return List.of();
        }
        List<String> headers = rows.get(0);
        Map<String, Integer> seen = new LinkedHashMap<>();
        for (String header : headers) {
            if (seen.putIfAbsent(header, 1) != null) {
                throw new IllegalArgumentException("Duplicate CSV header: " + header);
            }
        }
        List<Map<String, String>> mapped = new ArrayList<>(rows.size() - 1);
        for (int index = 1; index < rows.size(); index++) {
            List<String> row = rows.get(index);
            if (row.size() > headers.size()) {
                throw new IllegalArgumentException("CSV row " + (index + 1) + " has more values than headers");
            }
            Map<String, String> record = new LinkedHashMap<>();
            for (int column = 0; column < headers.size(); column++) {
                record.put(headers.get(column), column < row.size() ? row.get(column) : "");
            }
            mapped.add(Map.copyOf(record));
        }
        return List.copyOf(mapped);
    }

    public static List<Map<String, String>> readWithHeader(Path file) {
        Objects.requireNonNull(file, "file");
        try {
            return parseWithHeader(Files.readString(file, StandardCharsets.UTF_8));
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read CSV file: " + file, exception);
        }
    }

    /**
     * Renders rows with LF endings and a trailing newline. Fields containing
     * a comma, quote, or line break are quoted; {@code null} renders as empty.
     * Round-trips: {@code parse(render(rows))} returns the input (with nulls
     * as empty strings).
     */
    public static String render(List<? extends List<?>> rows) {
        Objects.requireNonNull(rows, "rows");
        StringBuilder output = new StringBuilder();
        for (List<?> row : rows) {
            Objects.requireNonNull(row, "row");
            for (int index = 0; index < row.size(); index++) {
                if (index > 0) {
                    output.append(',');
                }
                output.append(escape(row.get(index) == null ? "" : row.get(index).toString()));
            }
            output.append('\n');
        }
        return output.toString();
    }

    public static Path write(Path file, List<? extends List<?>> rows) {
        Objects.requireNonNull(file, "file");
        try {
            File.ensureParentDirectory(file);
            Files.writeString(file, render(rows), StandardCharsets.UTF_8);
            return file;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to write CSV file: " + file, exception);
        }
    }

    private static String escape(String value) {
        if (value.indexOf(',') < 0 && value.indexOf('"') < 0
                && value.indexOf('\n') < 0 && value.indexOf('\r') < 0) {
            return value;
        }
        return '"' + value.replace("\"", "\"\"") + '"';
    }
}
