# Install and Operate

## Installation

A plugin is a directory containing `plugin.json` and, when it declares a
backend capability, a backend jar. Copy it under the configured plugins
directory of an ITROOS Drive instance:

    plugins/<plugin-id>/
      plugin.json
      backend/plugin.jar

The directory name must equal the manifest `id`.

The example plugin packages exactly this layout to
`examples/simple-drive-test-editor/target/plugin/` on `mvn package`.

## Enabling and disabling

Plugins are enabled or disabled by an administrator in the admin UI
(`/admin/plugins`). Every change is audited, and the effective setting
is stored under `plugin.<id>.enabled`. Environment configuration takes
precedence over the admin UI; when the setting is managed externally the
UI reports a conflict instead of writing a contradictory value.

Whether enable/disable requires a restart is controlled by
`hotUnloadable`.

## Status and diagnostics

The admin UI reports each plugin's status — `loaded` or `error` — plus
the declared capabilities, dependencies and the error detail when
loading failed. Startup logs contain the same statuses.

Common load errors (error key → meaning):

- `plugin_manifest_read_failed` — `plugin.json` could not be read.
- `plugin_manifest_invalid` — one or more manifest fields are invalid.
- `plugin_id_mismatch` — the manifest `id` differs from the directory name.
- `plugin_artifact_required` — a backend capability is declared but `backend.artifact` is missing.
- `plugin_artifact_missing` — the declared jar does not exist.
- `plugin_artifact_invalid` — the jar path is not a valid local path.
- `plugin_adapter_class_missing` / `plugin_adapter_incompatible` / `plugin_adapter_creation_failed` — the declared `adapterClass` is missing, does not implement `EditableContentAdapter`, or could not be instantiated.
- `plugin_preview_class_missing` / `plugin_preview_incompatible` / `plugin_preview_creation_failed` — the same for `previewProviderClass`.

Loading is atomic: if any extension point fails, none of the plugin's
extension points are registered.

## Updating

To update a plugin, replace the plugin directory contents (a new
`plugin.json` and/or jar) and reload. If `hotUnloadable` is true the
plugin can be re-enabled without a restart; otherwise a restart is
required.

## Compatibility

A plugin declares the SDK API version it targets via `apiVersion`
(currently `1.0`). The core refuses to load a plugin with an
unsupported API version. Breaking changes to the SDK will require a new
major API version and a new `apiVersion` value in the manifest.
