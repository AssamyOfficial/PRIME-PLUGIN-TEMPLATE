# PRIME Development Standard

This repository follows the canonical shared standard maintained by PrimeAPI:

**[PRIME_DEVELOPMENT_STANDARD.md — PrimeAPI](https://github.com/AssamyOfficial/PrimeAPI/blob/main/PRIME_DEVELOPMENT_STANDARD.md)**

Read that document before implementing a new PRIME product. It is the authoritative source for:

- In-game color semantics and message formatting.
- Command, help, version/about, and tab-completion conventions.
- PrimeDev support contacts.
- Logging, diagnostics, and exception handling.
- PrimeAPI architecture and optional integration rules.
- Paper, Purpur, Spigot, and Folia compatibility claims.
- Java/Maven, configuration, testing, CI, and release gates.

The template intentionally links to one canonical document to prevent standards from drifting between repositories. If the canonical standard changes, new products should follow its current version.

## Starter-specific baseline

- Java 21, Maven, Paper API 1.20.6.
- Paper is the primary target.
- PrimeAPI is optional by default; preserve standalone behavior.
- Server APIs and PrimeAPI must not be shaded into consumer plugin JARs.
- Do not claim Folia support without a real implementation and verification.
- Keep meaningful changes in `CHANGELOG.md` under `Unreleased` until a release is prepared.
