package pl.windroos.sd.sdk;

import java.util.Set;

/**
 * Editable content adapter (ADR 0003 — adapter-style extension point).
 *
 * The adapter declares the MIME types/extensions it supports and converts raw
 * text into an editable representation and back. The core performs ACL,
 * lifecycle, legal hold, AV/quarantine, quota, versioning, conflict handling
 * and audit — the adapter does not write versions, does not touch the database
 * and does not decide permissions.
 */
public interface EditableContentAdapter {

    /** Stable provider identifier, e.g. {@code simple-drive.markdown}. */
    String providerId();

    /** Supported MIME types (canonical). */
    Set<String> mimeTypes();

    /** Supported extensions (without the dot, lowercase). */
    Set<String> extensions();

    /** Whether the adapter supports the given document (by MIME type or extension). */
    boolean supports(DocumentDescriptor document);

    /** Decodes the raw stored text into an editable representation. */
    EditableContent read(DocumentDescriptor document, String rawText);

    /** Serializes editable content back to the raw text stored as a blob. */
    String write(DocumentDescriptor document, EditableContent content);

    /** Text for full-text indexing (e.g. raw Markdown, not rendered HTML). */
    String extractForIndex(String rawText);
}
