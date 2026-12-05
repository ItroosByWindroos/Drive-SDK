package pl.windroos.sd.sdk;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Zadeklarowany manifest pluginu (`plugin.json`), wg BACKLOG_8 PLUG-1.2-BE. */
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
    /** Deklaracja assetów frontendowych (ADR 0003): entry to ścieżka względna, nie URL. */
    public record Frontend(@JsonProperty("entry") String entry) {}

    /** Deklaracja artefaktu backendowego (ADR 0003): względna ścieżka do JAR pluginu. */
    public record Backend(@JsonProperty("artifact") String artifact) {}

    /**
     * Deklaracja pojedynczego klucza konfiguracji pluginu (PLUG-4.1-BE).
     * Klucz jest względny; core namespacuje jako {@code plugin.<pluginId>.<key>}.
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
