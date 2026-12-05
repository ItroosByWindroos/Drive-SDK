# ITROOS Drive SDK

Public SDK and example plugins for building extensions against
ITROOS Drive.

> **Status: Preview.** The API is subject to change and no long-term
> compatibility is guaranteed yet.

## Purpose

This repository hosts the publicly available parts of ITROOS Drive:
the plugin SDK (Java interfaces and DTOs), the plugin manifest
specification, and a reference example plugin.

The ITROOS Drive core is proprietary and closed-source. It is not
distributed here, and plugins are built exclusively against the public
SDK — never against core internals.

## Layout

- `sdk/` — public Java SDK (interfaces + DTOs).
- `examples/simple-drive-test-editor/` — reference text/plain editor
  plugin, buildable end to end.
- `docs/` — plugin author documentation.

## Build

Requires JDK 17+ and Maven 3.9+.

    mvn test

Builds the SDK and the example plugin, then runs the contract and unit
tests. `mvn package` additionally produces an installable plugin package
at `examples/simple-drive-test-editor/target/plugin/`.

## Documentation

- [Getting started](docs/getting-started.md) — build and write your first plugin.
- [Manifest reference](docs/manifest.md) — `plugin.json` fields and validation.
- [Extension points](docs/extension-points.md) — `EditableContentAdapter` and `DocumentPreviewProvider`.
- [Java API](docs/java-api.md) — SDK types.
- [Frontend](docs/frontend.md) — frontend provider contract.
- [Install and operate](docs/install-and-operate.md) — installation, enable/disable, diagnostics.
- [Versioning](docs/versioning.md) — SDK version vs `apiVersion`.
- [Changelog](CHANGELOG.md) — release notes.
- [Contributing](CONTRIBUTING.md) — reporting issues and contributing.

## Licensing

- `sdk/` — Apache License 2.0 (see `LICENSE`).
- `examples/` — MIT License (see `examples/*/LICENSE`).

Third-party dependency licenses are listed in `THIRD_PARTY_LICENSES.md`.
