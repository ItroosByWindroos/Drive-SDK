package pl.windroos.sd.sdk;

/**
 * The v1 capability catalog (ADR 0003). Declared in the manifest and validated
 * by the core; an unknown capability blocks the plugin.
 */
public final class PluginCapabilities {

    /** Extension point: editable content adapter (the core performs the actual read/write). */
    public static final String EDITABLE_CONTENT = "editable-content";

    /** Extension point: document preview provider (read-only; the core selects and falls back). */
    public static final String PREVIEW_CONTENT = "preview-content";

    private PluginCapabilities() {
    }
}
