package pl.windroos.sd.sdk;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** The declared plugin manifest (`plugin.json`), per BACKLOG_8 PLUG-1.2-BE. */
public record PluginManifest(
    @JsonProperty("id") String id,
    @JsonProperty("name") String name,
    @JsonProperty("version") String version,
    @JsonProperty("apiVersion") String apiVersion,
    @JsonProperty("requires") List<String> requires,
    @JsonProperty("capabilities") List<String> capabilities,
    @JsonProperty("mimeTypes") List<String> mimeTypes,
    @JsonProperty("extensions") List<String> extensions,
    @JsonProperty("adapterClass") String adapterClass,
    @JsonProperty("previewProviderClass") String previewProviderClass,
    @JsonProperty("frontend") Frontend frontend,
    @JsonProperty("backend") Backend backend,
    @JsonProperty("config") List<ConfigItem> config,
    @JsonProperty("hotUnloadable") Boolean hotUnloadable
) {
    /** Frontend asset declaration (ADR 0003): entry is a relative path, not a URL. */
    public record Frontend(@JsonProperty("entry") String entry) {}

    /** Backend artifact declaration (ADR 0003): relative path to the plugin JAR. */
    public record Backend(@JsonProperty("artifact") String artifact) {}

    /**
     * Declaration of a single plugin configuration key (PLUG-4.1-BE).
     * The key is relative; the core namespaces it as {@code plugin.<pluginId>.<key>}.
     */
    public record ConfigItem(
        @JsonProperty("key") String key,
        @JsonProperty("type") String type,
        @JsonProperty("default") String defaultValue,
        @JsonProperty("description") String description,
        @JsonProperty("secret") Boolean secret,
        @JsonProperty("requires_restart") Boolean requiresRestart
    ) {}
}
