package io.javelin.support;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.regex.Pattern;

public final class Validation {
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final Pattern URL = Pattern.compile("^https?://[^\\s/$.?#].[^\\s]*$");
    private static final Pattern UUID = Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    private final Input input;
    private final ValidationRuleRegistry registry;
    private final Map<String, List<String>> errors = new LinkedHashMap<>();

    private Validation(Input input, ValidationRuleRegistry registry) {
        this.input = Objects.requireNonNull(input, "input");
        this.registry = registry;
    }

    public static Validation of(Input input) {
        return new Validation(input, null);
    }

    public static Validation of(Input input, ValidationRuleRegistry registry) {
        return new Validation(input, Objects.requireNonNull(registry, "registry"));
    }

    public Validation required(String key) {
        String value = input.text(key).orElse(null);
        if (Str.isBlank(value)) {
            addError(key, "is required");
        }
        return this;
    }

    public Validation requiredIf(String key, boolean condition) {
        if (condition) {
            required(key);
        }
        return this;
    }

    public Validation minLength(String key, int minInclusive) {
        String value = input.text(key).orElse(null);
        if (value == null || value.length() < minInclusive) {
            addError(key, "must be at least " + minInclusive + " characters");
        }
        return this;
    }

    public Validation maxLength(String key, int maxInclusive) {
        String value = input.text(key).orElse(null);
        if (value != null && value.length() > maxInclusive) {
            addError(key, "must be at most " + maxInclusive + " characters");
        }
        return this;
    }

    public Validation length(String key, int minInclusive, int maxInclusive) {
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        try {
            Validator.requireLength(value, minInclusive, maxInclusive, key + " must be between " + minInclusive + " and " + maxInclusive + " characters");
        } catch (IllegalArgumentException exception) {
            addError(key, exception.getMessage());
        }
        return this;
    }

    public Validation integer(String key) {
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        try {
            Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            addError(key, "must be an integer");
        }
        return this;
    }

    public Validation between(String key, int minInclusive, int maxInclusive) {
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        try {
            Validator.requireBetween(Integer.parseInt(value), minInclusive, maxInclusive, key + " must be between " + minInclusive + " and " + maxInclusive);
        } catch (RuntimeException exception) {
            addError(key, exception.getMessage());
        }
        return this;
    }

    public Validation matches(String key, Pattern pattern) {
        Objects.requireNonNull(pattern, "pattern");
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        try {
            Validator.requireMatches(value, pattern, key + " is invalid");
        } catch (IllegalArgumentException exception) {
            addError(key, exception.getMessage());
        }
        return this;
    }

    public Validation email(String key) {
        return matches(key, EMAIL);
    }

    public Validation url(String key) {
        return matches(key, URL);
    }

    public Validation uuid(String key) {
        return matches(key, UUID);
    }

    public Validation date(String key) {
        requireDate(key);
        return this;
    }

    public Validation before(String key, LocalDate date) {
        Objects.requireNonNull(date, "date");
        Optional<LocalDate> parsed = requireDate(key);
        if (parsed.isPresent() && !parsed.get().isBefore(date)) {
            addError(key, "must be before " + date);
        }
        return this;
    }

    public Validation after(String key, LocalDate date) {
        Objects.requireNonNull(date, "date");
        Optional<LocalDate> parsed = requireDate(key);
        if (parsed.isPresent() && !parsed.get().isAfter(date)) {
            addError(key, "must be after " + date);
        }
        return this;
    }

    /**
     * Requires {@code key} to equal {@code key + "_confirmation"} (for example
     * {@code password} and {@code password_confirmation}).
     */
    public Validation confirmed(String key) {
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        if (!Objects.equals(value, input.text(key + "_confirmation").orElse(null))) {
            addError(key, "confirmation does not match");
        }
        return this;
    }

    /**
     * Requires {@code exists} to return false for the value — wire it to a
     * repository check without coupling this module to the database, for
     * example {@code v.unique("email", email -> users.existsByEmail(email))}.
     */
    public Validation unique(String key, Predicate<String> exists) {
        Objects.requireNonNull(exists, "exists");
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        if (exists.test(value)) {
            addError(key, "has already been taken");
        }
        return this;
    }

    public Validation oneOf(String key, Collection<? extends String> allowed) {
        Objects.requireNonNull(allowed, "allowed");
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        try {
            Validator.requireOneOf(value, allowed, key + " is invalid");
        } catch (IllegalArgumentException exception) {
            addError(key, exception.getMessage());
        }
        return this;
    }

    public Validation pathExists(String key) {
        return path(key, path -> true, "must be a valid path");
    }

    public Validation fileExists(String key) {
        return path(key, Files::isRegularFile, "must be an existing file");
    }

    public Validation directoryExists(String key) {
        return path(key, Files::isDirectory, "must be an existing directory");
    }

    public Validation readableFile(String key) {
        return path(key, path -> Files.isRegularFile(path) && Files.isReadable(path), "must be a readable file");
    }

    public Validation writableFile(String key) {
        return path(key, path -> Files.exists(path) && Files.isWritable(path), "must be a writable file");
    }

    public Validation hasExtension(String key, String... allowedExtensions) {
        Objects.requireNonNull(allowedExtensions, "allowedExtensions");
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        List<String> normalized = Arrays.stream(allowedExtensions)
                .filter(Objects::nonNull)
                .map(extension -> extension.startsWith(".") ? extension.substring(1) : extension)
                .map(extension -> extension.toLowerCase(java.util.Locale.ROOT))
                .toList();
        String actual = value.toLowerCase(java.util.Locale.ROOT);
        int dot = actual.lastIndexOf('.');
        String extension = dot >= 0 ? actual.substring(dot + 1) : "";
        if (!normalized.contains(extension)) {
            addError(key, "must have one of the allowed extensions: " + String.join(", ", normalized));
        }
        return this;
    }

    public Validation maxBytes(String key, long maxBytes) {
        return path(key, path -> {
            try {
                return Files.exists(path) && Files.size(path) <= maxBytes;
            } catch (Exception exception) {
                return false;
            }
        }, "must be at most " + maxBytes + " bytes");
    }

    public Validation rule(ValidationRule... rules) {
        Objects.requireNonNull(rules, "rules");
        for (ValidationRule rule : rules) {
            custom(rule);
        }
        return this;
    }

    public Validation custom(ValidationRule rule) {
        Objects.requireNonNull(rule, "rule");
        rule.validate(input).ifPresent(message -> addError(rule.key(), message));
        return this;
    }

    public Validation rule(String name) {
        if (registry == null) {
            throw new IllegalStateException("Validation rule registry is not configured");
        }
        return custom(registry.find(name).orElseThrow(() -> new IllegalArgumentException("Unknown validation rule: " + name)));
    }

    public Map<String, List<String>> errors() {
        Map<String, List<String>> snapshot = new LinkedHashMap<>();
        for (Map.Entry<String, List<String>> entry : errors.entrySet()) {
            snapshot.put(entry.getKey(), List.copyOf(entry.getValue()));
        }
        return Map.copyOf(snapshot);
    }

    public Input validate() {
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(formatErrors());
        }
        return input;
    }

    private void addError(String key, String message) {
        errors.computeIfAbsent(key, ignored -> new ArrayList<>()).add(message);
    }

    private Validation path(String key, java.util.function.Predicate<Path> predicate, String message) {
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return this;
        }
        try {
            Path path = Path.of(value).toAbsolutePath().normalize();
            if (!predicate.test(path)) {
                addError(key, message);
            }
        } catch (RuntimeException exception) {
            addError(key, message);
        }
        return this;
    }

    private Optional<LocalDate> requireDate(String key) {
        String value = input.text(key).orElse(null);
        if (value == null) {
            addError(key, "is required");
            return Optional.empty();
        }
        Optional<LocalDate> parsed = Date.parseDate(value);
        if (parsed.isEmpty()) {
            addError(key, "must be a valid date (YYYY-MM-DD)");
        }
        return parsed;
    }    private String formatErrors() {
        StringBuilder builder = new StringBuilder("Validation failed");
        for (Map.Entry<String, List<String>> entry : errors.entrySet()) {
            builder.append(System.lineSeparator())
                    .append(entry.getKey())
                    .append(": ")
                    .append(String.join(", ", entry.getValue()));
        }
        return builder.toString();
    }
}
