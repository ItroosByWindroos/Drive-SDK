# Contributing

Thanks for your interest in the ITROOS Drive SDK.

## Reporting issues

Use the [issue tracker](../../issues) to report bugs or request features.
When reporting a bug, include:

- the SDK version and the `apiVersion` your plugin targets,
- the ITROOS Drive version (if known),
- a minimal reproduction,
- the relevant error key shown in the admin UI (if any).

## Contributing code

This repository is a snapshot of the public SDK, published from the
private ITROOS Drive monorepo. Code contributions are welcome as pull
requests, but they are re-applied to the source of truth rather than
merged here directly. Keep changes limited to the public SDK, the
example plugin and the documentation.

## Development

    mvn test      # build and test the SDK and the example plugin
    mvn verify    # additionally produce the example plugin package
