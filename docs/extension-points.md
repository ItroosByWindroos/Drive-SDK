# Extension Points

Plugins extend ITROOS Drive through explicit, narrow extension points.
In v1 there are exactly two, both backend-side:

- `editable-content` — `EditableContentAdapter`
- `preview-content` — `DocumentPreviewProvider`

Other extension points described in the architecture (document actions,
page providers, event listeners, index extractors, and so on) are not
available yet and must not be assumed.

## EditableContentAdapter (`editable-content`)

Transforms raw stored text into an editable representation and back.

    public interface EditableContentAdapter {
        String providerId();
        Set<String> mimeTypes();
        Set<String> extensions();
        boolean supports(DocumentDescriptor document);
        EditableContent read(DocumentDescriptor document, String rawText);
        String write(DocumentDescriptor document, EditableContent content);
        String extractForIndex(String rawText);
    }

The adapter never writes versions, never touches the database and never
decides permissions. The core owns ACL, lifecycle, legal hold,
AV/quarantine, quota, versioning, conflict handling and audit. The
adapter only converts content.

## DocumentPreviewProvider (`preview-content`)

Declares a preview type for the documents it supports.

    public interface DocumentPreviewProvider {
        String providerId();
        boolean supports(DocumentDescriptor document);
        String previewType();
    }

The core selects a provider deterministically and falls back to the
built-in preview when no provider matches or the plugin is disabled.
Rendering the preview is the frontend's responsibility, as with the
built-in types.

## Lifecycle

1. At startup the core scans the configured plugins directory for
   `<plugin-id>/plugin.json`.
2. The manifest is read and validated (see
   [Manifest reference](manifest.md)).
3. Backend capabilities are bound to their extension points: the core
   loads the declared classes from `backend.artifact` through a
   per-plugin class loader and instantiates them.
4. On success the plugin is registered and enabled; on any error the
   plugin is reported as `error` and none of its extension points are
   registered (atomic load).
5. Enabling or disabling a plugin detaches or re-attaches its extension
   points; `hotUnloadable` controls whether that happens without a
   restart.

## What the core owns

Plugins are trusted extensions, but less trusted than the core. The core
always enforces authentication, authorization, ACL, legal hold, archive
and retention state, AV/quarantine state, quota, version conflict
detection and audit. Plugins must not:

- connect to the ITROOS Drive database or read internal tables,
- write storage outside the core document/version APIs,
- import internal application classes,
- decide whether an operation is allowed,
- load remote frontend code or reference remote artifacts.

The SDK's boundary test enforces "SDK imports only the JDK and Jackson
annotations", and the example plugin's boundary test enforces "plugin
imports only the public SDK and the JDK".
