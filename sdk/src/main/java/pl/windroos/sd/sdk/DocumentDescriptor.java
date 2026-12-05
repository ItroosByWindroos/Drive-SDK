package pl.windroos.sd.sdk;

import java.util.UUID;

/**
 * Minimalny opis dokumentu przekazywany adapterom edytowalnej treści (publiczne
 * SDK, ADR 0003). Nie zawiera ACL, repozytoriów ani stanu lifecycle; core
 * pozostaje właścicielem tych decyzji.
 */
public record DocumentDescriptor(
    UUID id,
    String filename,
    String extension,
    String mimeType,
    UUID folderId
) {
}
