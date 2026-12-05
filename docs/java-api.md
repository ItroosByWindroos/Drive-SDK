# Java API

The SDK is the package `pl.windroos.sd.sdk`, artifact
`pl.windroos:sd-sdk:1.0.0-SNAPSHOT`. It contains interfaces and DTOs
only — no repositories, services or internal classes.

## DocumentDescriptor

Minimal document description passed to adapters and providers. It does
not contain ACL, repositories or lifecycle state.

    public record DocumentDescriptor(
        UUID id,
        String filename,
        String extension,
        String mimeType,
        UUID folderId
    )

## EditableContent

Editable representation of document content.

    public record EditableContent(String contentType, String text)

## EditableContentAdapter

See [Extension points](extension-points.md).

## DocumentPreviewProvider

See [Extension points](extension-points.md).

## PluginCapabilities

The v1 capability catalog, used in `plugin.json`:

- `EDITABLE_CONTENT` = `"editable-content"`
- `PREVIEW_CONTENT` = `"preview-content"`

## PluginManifest

Deserialization target for `plugin.json`. Its fields mirror the manifest
(see [Manifest reference](manifest.md)); nested records are `Frontend`,
`Backend` and `ConfigItem`.

## PluginStatus

Status of a loaded plugin, as exposed by the admin UI and startup logs:

    public record PluginStatus(
        String id,
        String name,
        String version,
        String status,        // "loaded" | "error"
        List<String> capabilities,
        List<String> requires,
        String error,
        String frontendEntry,
        String backendArtifact,
        boolean enabled
    )

## Using the SDK

Add it as a `provided` dependency. The core supplies the classes at
runtime, so do not bundle the SDK into your plugin jar:

    <dependency>
      <groupId>pl.windroos</groupId>
      <artifactId>sd-sdk</artifactId>
      <version>1.0.0-SNAPSHOT</version>
      <scope>provided</scope>
    </dependency>
