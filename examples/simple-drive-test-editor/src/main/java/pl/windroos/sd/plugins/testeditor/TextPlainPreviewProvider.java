package pl.windroos.sd.plugins.testeditor;

import pl.windroos.sd.sdk.DocumentDescriptor;
import pl.windroos.sd.sdk.DocumentPreviewProvider;

/**
 * Referencyjny provider podglądu pluginu {@code simple-drive.test-editor}
 * (BACKLOG_8 PLUG-2.1-BE): deklaruje podgląd {@code text} dla {@code text/plain}.
 * Pokazuje, że plugin ładuje provider preview przez manifest i rejestruje go
 * w rejestrze core wyłącznie przez publiczne SDK (bez importu internals).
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
