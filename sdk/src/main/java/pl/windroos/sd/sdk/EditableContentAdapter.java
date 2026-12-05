package pl.windroos.sd.sdk;

import java.util.Set;

/**
 * Adapter edytowalnej treści (ADR 0003 — adapter-style extension point).
 *
 * Adapter deklaruje obsługiwane MIME/rozszerzenia i przekształca surowy tekst
 * w edytowalną reprezentację i z powrotem. Core wykonuje ACL, lifecycle,
 * legal hold, AV/quarantine, quota, wersjonowanie, konflikt i audyt — adapter
 * nie zapisuje wersji, nie dotyka bazy i nie decyduje o uprawnieniach.
 */
public interface EditableContentAdapter {

    /** Stabilny identyfikator providera, np. {@code simple-drive.markdown}. */
    String providerId();

    /** Obsługiwane typy MIME (kanoniczne). */
    Set<String> mimeTypes();

    /** Obsługiwane rozszerzenia (bez kropki, lowercase). */
    Set<String> extensions();

    /** Czy adapter obsługuje dany dokument (po MIME albo rozszerzeniu). */
    boolean supports(DocumentDescriptor document);

    /** Dekoduje surowy tekst wersji do edytowalnej reprezentacji. */
    EditableContent read(DocumentDescriptor document, String rawText);

    /** Serializuje edytowalną treść do surowego tekstu zapisywanego jako blob. */
    String write(DocumentDescriptor document, EditableContent content);

    /** Tekst do indeksowania FTS (np. surowy Markdown, nie renderowany HTML). */
    String extractForIndex(String rawText);
}
