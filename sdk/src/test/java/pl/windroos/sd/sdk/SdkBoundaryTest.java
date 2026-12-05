package pl.windroos.sd.sdk;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Public SDK boundary (BACKLOG_8 PLUG-1.1-BE): the package {@code pl.windroos.sd.sdk}
 * may import only the JDK and Jackson annotations. Importing repositories,
 * core services or JAX-RS classes breaks the "closed core, public SDK" contract.
 */
class SdkBoundaryTest {

    private static final Set<String> ALLOWED_PREFIXES = Set.of(
        "java.",
        "com.fasterxml.jackson.annotation.");

    @Test
    @DisplayName("SDK does not import core internals")
    void sdkImportsAreBounded() throws IOException {
        Path sdkDir = Path.of("src/main/java/pl/windroos/sd/sdk");
        assertNotNull(sdkDir, "SDK directory not found (src/main/java/pl/windroos/sd/sdk)");
        assertTrue(Files.isDirectory(sdkDir), "SDK directory does not exist");

        Pattern importPattern = Pattern.compile("^\\s*import\\s+([\\w.]+)\\s*;");
        List<String> violations = new ArrayList<>();

        try (Stream<Path> files = Files.walk(sdkDir)) {
            for (Path file : files.filter(p -> p.toString().endsWith(".java")).toList()) {
                for (String line : Files.readAllLines(file)) {
                    Matcher m = importPattern.matcher(line);
                    if (m.matches()) {
                        String imported = m.group(1);
                        if (ALLOWED_PREFIXES.stream().noneMatch(imported::startsWith)) {
                            violations.add(file.getFileName() + " importuje " + imported);
                        }
                    }
                }
            }
        }
        assertTrue(violations.isEmpty(),
            "SDK imports types outside the allowed set:\n" + String.join("\n", violations));
    }
}
