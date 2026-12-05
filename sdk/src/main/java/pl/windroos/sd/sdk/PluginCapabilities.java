package pl.windroos.sd.sdk;

/**
 * Katalog capability v1 (ADR 0003). Deklarowane w manifeście i walidowane
 * przez core; nieznana capability blokuje plugin.
 */
public final class PluginCapabilities {

    /** Extension point: adapter edytowalnej treści (read/write realizuje core). */
    public static final String EDITABLE_CONTENT = "editable-content";

    /** Extension point: provider podglądu dokumentu (read-only; core wybiera i fallbackuje). */
    public static final String PREVIEW_CONTENT = "preview-content";

    private PluginCapabilities() {
    }
}
