package pl.windroos.sd.sdk;

import java.util.UUID;

/**
 * Minimal document description passed to editable content adapters (public
 * SDK, ADR 0003). It contains no ACL, repositories or lifecycle state; the
 * core remains the owner of those decisions.
 */
public record DocumentDescriptor(
    UUID id,
    String filename,
    String extension,
    String mimeType,
    UUID folderId
) {
}
