package pl.windroos.sd.sdk;

/**
 * Document preview extension point (ADR 0003, BACKLOG_8 PLUG-2.1-BE).
 *
 * A provider declares the preview type it supports for a given document
 * (e.g. {@code image}, {@code pdf}, {@code text} or a custom type). The core
 * selects a provider deterministically and falls back to the built-in preview
 * when the provider is missing or disabled. Rendering the preview remains the
 * frontend's responsibility (as with built-in types).
 */
public interface DocumentPreviewProvider {

    /** Stable provider identifier, e.g. {@code simple-drive.markdown}. */
    String providerId();

    /** Whether the provider supports a preview for the given document (by MIME type or extension). */
    boolean supports(DocumentDescriptor document);

    /** Canonical preview type, e.g. {@code image}, {@code pdf}, {@code text} or a custom type. */
    String previewType();
}
