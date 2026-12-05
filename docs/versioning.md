# Versioning

This document explains the two version numbers in play and what they
guarantee.

## Preview status

The SDK is currently a **preview**. Until a stable `1.0.0` is released,
no long-term compatibility is guaranteed. Breaking changes may happen
without a major version bump.

## SDK artifact version (`pl.windroos:sd-sdk`)

The SDK library follows Semantic Versioning (`MAJOR.MINOR.PATCH`):

- `0.1.0` is the first preview release.
- A change in the public Java API or the manifest schema is a **breaking
  change**. Once the SDK reaches `1.0.0`, breaking changes require a new
  MAJOR version.
- During preview (`0.x`), breaking changes may occur between MINOR
  releases without notice.

## Plugin API version (`apiVersion` in `plugin.json`)

The `apiVersion` field is the *plugin API contract* version, independent
of the artifact version. A plugin declares the API version it targets:

- The current supported value is `1.0`.
- The core refuses to load a plugin whose `apiVersion` is unsupported.
- Breaking changes to the contract introduce a new `apiVersion` (for
  example `2.0`), while the core may keep accepting `1.0` for a
  transition period.

## What this means for plugin authors

- Build against a specific `pl.windroos:sd-sdk` version.
- Declare the `apiVersion` your plugin targets in the manifest.
- During preview, re-check the changelog on every update — the API may
  change.
