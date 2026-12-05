package io.javelin.cli;

import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class NativeImageConfigTest {
    @Test
    void includesGeneratorTemplatesInNativeImage() throws Exception {
        try (InputStream stream = getClass().getResourceAsStream(
                "/META-INF/native-image/io.github.memran.javelin/javelin-console/native-image.properties")) {
            assertNotNull(stream, "native-image.properties is missing");
            String args = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            assertTrue(args.contains("stubs/.*"), "Generator templates must be embedded in the native CLI");
        }
    }
}
