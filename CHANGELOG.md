# Changelog

All notable changes to the ITROOS Drive SDK are documented here.
The format follows [Keep a Changelog](https://keepachangelog.com/), and
versioning follows [Semantic Versioning](https://semver.org/).

## [0.1.0] - 2026-12-05

First preview release.

### Added

- Public Java SDK (`pl.windroos.sd.sdk`) with interfaces and DTOs only:
  - `DocumentDescriptor`, `EditableContent`
  - `EditableContentAdapter` (`editable-content` extension point)
  - `DocumentPreviewProvider` (`preview-content` extension point)
  - `PluginManifest`, `PluginStatus`, `PluginCapabilities`
- Plugin manifest specification (`plugin.json`) with validation rules.
- Reference example plugin `simple-drive.test-editor` (text/plain editor),
  buildable end to end.
- Plugin author documentation (`docs/`).
- GitHub Actions CI (`mvn verify`).

### Known limitations

- Preview status: no long-term compatibility guarantee.
- Frontend plugins are bundled with the core UI; external frontend plugin
  packaging is not yet supported.
- Only two extension points (`editable-content`, `preview-content`) are
  available.
