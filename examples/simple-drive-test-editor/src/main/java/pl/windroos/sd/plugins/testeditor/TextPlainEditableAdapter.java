package pl.windroos.sd.plugins.testeditor;

import pl.windroos.sd.sdk.DocumentDescriptor;
import pl.windroos.sd.sdk.EditableContent;
import pl.windroos.sd.sdk.EditableContentAdapter;

import java.util.Set;

/**
 * Referencyjny plugin `simple-drive.test-editor` (BACKLOG_8 PLUG-5-BE): adapter
 * edytowalnej treści dla `text/plain`. Pokazuje, że plugin ładuje się przez
 * loader i rejestruje w rejestrze core wyłącznie przez publiczne SDK
 * (bez importu internals).
 */
public final class TextPlainEditableAdapter implements EditableContentAdapter {

    public static final String PROVIDER_ID = "simple-drive.test-editor";

    private static final String MIME = "text/plain";
    private static final Set<String> MIME_TYPES = Set.of(MIME);
    private static final Set<String> EXTENSIONS = Set.of("txt");

    @Override public String providerId() { return PROVIDER_ID; }
    @Override public Set<String> mimeTypes() { return MIME_TYPES; }
    @Override public Set<String> extensions() { return EXTENSIONS; }

    @Override
    public boolean supports(DocumentDescriptor document) {
        if (document.mimeType() != null && MIME.equalsIgnoreCase(document.mimeType())) {
            return true;
        }
        return document.extension() != null
            && EXTENSIONS.contains(document.extension().toLowerCase());
    }

    @Override public EditableContent read(DocumentDescriptor document, String rawText) {
        return new EditableContent(MIME, rawText);
    }

    @Override public String write(DocumentDescriptor document, EditableContent content) {
        return content.text();
    }

    @Override public String extractForIndex(String rawText) {
        return rawText;
    }
}
