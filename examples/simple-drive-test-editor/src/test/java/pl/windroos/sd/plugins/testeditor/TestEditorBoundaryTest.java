package pl.windroos.sd.plugins.testeditor;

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

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * SDK boundary (PLUG-5.4-BE): the reference plugin may import only the public
 * {@code pl.windroos.sd.sdk} and the JDK. Importing core repositories/services
 * breaks the "closed core, public SDK" model.
 */
class TestEditorBoundaryTest {

    private static final Set<String> ALLOWED_PREFIXES = Set.of(
        "java.",
        "pl.windroos.sd.sdk.");

    @Test
    @DisplayName("plugin imports only the public SDK + JDK")
    void pluginImportsAreBounded() throws IOException {
        Path srcDir = Path.of("src/main/java");
        Pattern importPattern = Pattern.compile("^\\s*import\\s+([\\w.]+)\\s*;");
        List<String> violations = new ArrayList<>();

        try (Stream<Path> files = Files.walk(srcDir)) {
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
            "Plugin imports outside the public SDK:\n" + String.join("\n", violations));
    }
}
