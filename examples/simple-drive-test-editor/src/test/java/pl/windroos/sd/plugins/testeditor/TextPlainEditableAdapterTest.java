package pl.windroos.sd.plugins.testeditor;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.windroos.sd.sdk.DocumentDescriptor;
import pl.windroos.sd.sdk.EditableContent;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextPlainEditableAdapterTest {

    private final TextPlainEditableAdapter adapter = new TextPlainEditableAdapter();

    @Test
    @DisplayName("supports text/plain and the txt extension")
    void supports() {
        assertTrue(adapter.supports(new DocumentDescriptor(null, "a.txt", "txt", "text/plain", null)));
        assertTrue(adapter.supports(new DocumentDescriptor(null, "a.txt", "txt", null, null)));
        assertFalse(adapter.supports(new DocumentDescriptor(null, "a.md", "md", "text/markdown", null)));
    }

    @Test
    @DisplayName("read/write roundtrip preserves content")
    void roundtrip() {
        DocumentDescriptor doc = new DocumentDescriptor(null, "a.txt", "txt", "text/plain", null);
        EditableContent content = adapter.read(doc, "hello");
        assertEquals("text/plain", content.contentType());
        assertEquals("hello", content.text());
        assertEquals("hello", adapter.write(doc, content));
        assertEquals("hello", adapter.extractForIndex("hello"));
    }

    @Test
    @DisplayName("declares a stable providerId")
    void providerId() {
        assertEquals("simple-drive.test-editor", adapter.providerId());
    }
}
