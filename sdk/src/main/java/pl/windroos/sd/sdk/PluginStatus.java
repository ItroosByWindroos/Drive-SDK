package pl.windroos.sd.sdk;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Status załadowanego pluginu (do `/admin/plugins` i logów startowych). */
public record PluginStatus(
    @JsonProperty("id") String id,
    @JsonProperty("name") String name,
    @JsonProperty("version") String version,
    @JsonProperty("status") String status, // loaded | error
    @JsonProperty("capabilities") List<String> capabilities,
    @JsonProperty("requires") List<String> requires,
    @JsonProperty("error") String error,
    @JsonProperty("frontend_entry") String frontendEntry,
    @JsonProperty("backend_artifact") String backendArtifact,
    @JsonProperty("enabled") boolean enabled
) {
}
