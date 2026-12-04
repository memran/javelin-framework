package io.javelin.cli.generator;

import io.javelin.cli.CliException;

import java.util.ArrayList;
import java.util.List;

/** Adds or removes a fully-qualified provider class from a YAML providers list. */
public final class ProviderRegistration {
    private ProviderRegistration() {
    }

    public static String update(String yaml, String providerClass, boolean add) {
        String[] lines = yaml.split("\\R", -1);
        boolean section = false;
        for (String line : lines) {
            if (line.trim().equals("providers:")) {
                section = true;
            }
        }
        if (!section) {
            throw new CliException("No providers: section in config/app.yaml",
                    "Add 'providers:' before registering a provider class.");
        }
        String entry = "  - " + providerClass;
        boolean present = List.of(lines).contains(entry);
        if (add == present) {
            return yaml;
        }
        List<String> result = new ArrayList<>();
        boolean inProviders = false;
        boolean inserted = false;
        for (String line : lines) {
            if (line.trim().equals("providers:")) {
                inProviders = true;
            } else if (inProviders && !line.startsWith("  - ") && !line.isBlank()) {
                inProviders = false;
            }
            if (!add && line.equals(entry)) {
                continue;
            }
            result.add(line);
            if (add && !inserted && inProviders && line.trim().equals("providers:")) {
                result.add(entry);
                inserted = true;
            }
        }
        return String.join(System.lineSeparator(), result);
    }
}
