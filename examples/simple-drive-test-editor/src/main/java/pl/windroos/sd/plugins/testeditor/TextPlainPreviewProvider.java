package pl.windroos.sd.plugins.testeditor;

import pl.windroos.sd.sdk.DocumentDescriptor;
import pl.windroos.sd.sdk.DocumentPreviewProvider;

/**
 * Reference preview provider for the {@code simple-drive.test-editor} plugin
 * (BACKLOG_8 PLUG-2.1-BE): declares a {@code text} preview for {@code text/plain}.
 * Shows that a plugin loads the preview provider via the manifest and registers
 * it in the core registry exclusively via the public SDK (without importing
 * internals).
 */
public final class TextPlainPreviewProvider implements DocumentPreviewProvider {

    public static final String PROVIDER_ID = "simple-drive.test-editor";

    private static final String MIME = "text/plain";

    @Override public String providerId() { return PROVIDER_ID; }

    @Override public boolean supports(DocumentDescriptor document) {
        if (document.mimeType() != null && MIME.equalsIgnoreCase(document.mimeType())) {
            return true;
        }
        return document.extension() != null
            && "txt".equals(document.extension().toLowerCase());
    }

    @Override public String previewType() { return "text"; }
}
