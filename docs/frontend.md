# Frontend

Frontend plugins register preview and editor providers against a
controlled frontend API.

> **v1 limitation.** In the current preview release, frontend plugin
> modules are bundled with the ITROOS Drive single-page application and
> enabled by id. An external plugin cannot yet ship its own
> `frontend/plugin.js`; the `frontend.entry` manifest field is declared
> but not honored for third-party packaging. This page documents the
> contract for reference.

## Provider contract

A module registers providers through `pluginApi`:

    pluginApi.register(kind, provider)
    pluginApi.list(kind)
    pluginApi.find(kind, document)

`kind` is one of `preview` or `editor`.

A preview provider:

    {
      id: 'simple-drive.test-editor.preview',
      mimeTypes: ['text/plain'],
      extensions: ['txt'],
      supports(document) { /* ... */ },
      component: 'sd-test-editor-preview'
    }

The preview component receives a context with `text`, `truncated` and
`t` (translation helper).

An editor provider:

    {
      id: 'simple-drive.test-editor.editor',
      mimeTypes: ['text/plain'],
      extensions: ['txt'],
      supports(document) { /* ... */ },
      component: 'sd-test-editor-textarea'
    }

The editor component receives a context with `source`, `readOnly`,
`version`, `dirty`, `document` and `t`.

## Rules

Frontend plugin code must use the provided `pluginApi` and per-operation
context only. It must not import the application router, session
internals, page view models or the internal API client.

## Loading

The core UI loads only the modules the backend registry reports as
enabled. A single broken module is isolated and reported in the admin
status; it does not take down the application.
