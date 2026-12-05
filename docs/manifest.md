# Manifest Reference

Every plugin ships a `plugin.json` manifest at the root of its plugin
directory. The manifest is the source of truth for how the core loads,
validates and enables the plugin.

## Layout

    plugins/<plugin-id>/
      plugin.json
      backend/plugin.jar   (required when a backend capability is declared)

The manifest `id` must equal the directory name.

## Fields

- `id` (string, required) — stable plugin identifier, e.g.
  `simple-drive.test-editor`. Must match the directory name.
- `name` (string, required) — human-readable name.
- `version` (string, required) — plugin version, e.g. `1.0.0`.
- `apiVersion` (string, required) — the SDK API version the plugin
  targets. Currently only `1.0` is supported.
- `requires` (string[]) — dependencies on core modules or other plugins,
  e.g. `["simple-drive.core"]`.
- `capabilities` (string[]) — requested capabilities. In v1 only two
  values are valid: `editable-content` and `preview-content`. An unknown
  capability blocks the plugin.
- `mimeTypes` (string[]) — MIME types the plugin handles.
- `extensions` (string[]) — file extensions the plugin handles
  (lowercase, without the dot).
- `adapterClass` (string) — fully-qualified class name of the
  `EditableContentAdapter` implementation. Required when
  `editable-content` is declared.
- `previewProviderClass` (string) — fully-qualified class name of the
  `DocumentPreviewProvider` implementation. Required when
  `preview-content` is declared.
- `frontend.entry` (string) — relative path to the frontend module. In
  v1 frontend modules are bundled with the core UI; see
  [Frontend](frontend.md). Must be a relative path inside the plugin
  (no URLs, no `..`).
- `backend.artifact` (string) — relative path to the backend jar inside
  the plugin directory, e.g. `backend/plugin.jar`. Must end in `.jar`
  and be a relative path (no URLs, no `..`).
- `config[]` — declared configuration keys:
  - `key` (string, required) — relative key; the core namespaces it as
    `plugin.<id>.<key>`.
  - `type` (string, required) — one of `string`, `int`, `boolean`, `json`.
  - `default` (string) — default value, validated against `type`.
  - `description` (string) — human-readable description.
  - `secret` (boolean) — the value is masked in the admin UI.
  - `requires_restart` (boolean) — changing the value requires an
    application restart.
- `hotUnloadable` (boolean) — whether the plugin can be enabled/disabled
  without a restart.

## Validation

The core validates the manifest before loading. The main rules are:

- `id`, `name`, `version` and `apiVersion` are required.
- `apiVersion` must be `1.0`.
- `capabilities` may only contain `editable-content` and
  `preview-content`.
- `editable-content` requires `adapterClass`; `preview-content` requires
  `previewProviderClass`.
- `backend.artifact` must be a relative `.jar` path; `frontend.entry`
  must be a relative path (no URLs, no `..`, no absolute paths).
- `config` keys must be unique (case-insensitive), non-empty and without
  spaces; `type` must be one of `string`, `int`, `boolean`, `json`;
  `default` must match `type`.

See [Install and operate](install-and-operate.md) for the error codes
these rules produce.

## Example

    {
      "id": "simple-drive.test-editor",
      "name": "Test Editor",
      "version": "1.0.0",
      "apiVersion": "1.0",
      "requires": ["simple-drive.core"],
      "capabilities": ["editable-content", "preview-content"],
      "mimeTypes": ["text/plain"],
      "extensions": ["txt"],
      "adapterClass": "pl.windroos.sd.plugins.testeditor.TextPlainEditableAdapter",
      "previewProviderClass": "pl.windroos.sd.plugins.testeditor.TextPlainPreviewProvider",
      "frontend": { "entry": "frontend/plugin.js" },
      "backend": { "artifact": "backend/plugin.jar" },
      "hotUnloadable": true,
      "config": [
        {
          "key": "max_edit_size_bytes",
          "type": "int",
          "default": "1048576",
          "description": "Maximum editable text/plain content size in bytes"
        }
      ]
    }
