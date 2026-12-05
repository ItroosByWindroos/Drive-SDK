# Getting Started

This guide walks through building the SDK, understanding the example
plugin, and writing a minimal plugin of your own.

## Prerequisites

- JDK 17 or newer.
- Maven 3.9 or newer.

## Build and test

    mvn test

This builds the `sdk` module and the example plugin, then runs the
contract and unit tests. A passing build means the SDK compiles against
nothing but the JDK and Jackson annotations, and the example plugin
compiles against nothing but the public SDK.

## Anatomy of the example plugin

The reference plugin is `examples/simple-drive-test-editor/`:

- `plugin.json` — the manifest.
- `src/main/java/pl/windroos/sd/plugins/testeditor/TextPlainEditableAdapter.java` — an `EditableContentAdapter` for `text/plain`.
- `src/main/java/pl/windroos/sd/plugins/testeditor/TextPlainPreviewProvider.java` — a `DocumentPreviewProvider` for `text/plain`.
- `src/test/...` — unit and boundary tests.

## Write your own plugin

1. Create a new Maven project that depends on
   `pl.windroos:sd-sdk:1.0.0-SNAPSHOT` with scope `provided`.
2. Implement `EditableContentAdapter`, `DocumentPreviewProvider`, or
   both (see [Extension points](extension-points.md)).
3. Write a `plugin.json` manifest (see [Manifest reference](manifest.md)).
4. Package it: the jar plus `plugin.json` form a plugin directory.
5. Install it on an ITROOS Drive instance (see
   [Install and operate](install-and-operate.md)).

## Packaging

Running `mvn package` on the example produces an installable plugin
package under `examples/simple-drive-test-editor/target/plugin/`:

    target/plugin/
      plugin.json
      backend/plugin.jar

That directory is what gets copied onto the server, under the
configured plugins directory, as `plugins/<plugin-id>/`.
