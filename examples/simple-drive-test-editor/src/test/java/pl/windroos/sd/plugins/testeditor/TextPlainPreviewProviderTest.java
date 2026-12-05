package pl.windroos.sd.plugins.testeditor;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.windroos.sd.sdk.DocumentDescriptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextPlainPreviewProviderTest {

    private final TextPlainPreviewProvider provider = new TextPlainPreviewProvider();

    @Test
    @DisplayName("supports text/plain and returns preview type text")
    void supportsAndType() {
        assertTrue(provider.supports(new DocumentDescriptor(null, "a.txt", "txt", "text/plain", null)));
        assertFalse(provider.supports(new DocumentDescriptor(null, "a.md", "md", "text/markdown", null)));
        assertEquals("text", provider.previewType());
        assertEquals("simple-drive.test-editor", provider.providerId());
    }
}
