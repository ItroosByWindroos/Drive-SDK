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
 * Granica publicznego SDK (BACKLOG_8 PLUG-1.1-BE): pakiet {@code pl.windroos.sd.sdk}
 * może importować wyłącznie JDK i adnotacje Jacksona. Import repozytoriów,
 * serwisów core ani klas JAX-RS łamie kontrakt „closed core, public SDK".
 */
class SdkBoundaryTest {

    private static final Set<String> ALLOWED_PREFIXES = Set.of(
        "java.",
        "com.fasterxml.jackson.annotation.");

    @Test
    @DisplayName("SDK nie importuje internals core")
    void sdkImportsAreBounded() throws IOException {
        Path sdkDir = Path.of("src/main/java/pl/windroos/sd/sdk");
        assertNotNull(sdkDir, "nie znaleziono katalogu SDK (src/main/java/pl/windroos/sd/sdk)");
        assertTrue(Files.isDirectory(sdkDir), "katalog SDK nie istnieje");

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
            "SDK importuje typy spoza dozwolonego zbioru:\n" + String.join("\n", violations));
    }
}
