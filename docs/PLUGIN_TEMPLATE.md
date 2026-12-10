# PRIME Plugin Template — Development Guide

This guide explains how to turn this repository into a new PRIME Minecraft plugin. The canonical shared engineering standard is maintained in [PrimeAPI](https://github.com/AssamyOfficial/PrimeAPI/blob/main/PRIME_DEVELOPMENT_STANDARD.md); this repository includes a synchronized copy for convenient reference.

## 1. Rename the starter

Update all of the following together:

- Maven `artifactId`, `name`, and `finalName` in `pom.xml`.
- Java package and main class under `src/main/java`.
- `name`, `main`, and description in `plugin.yml`.
- Root command, aliases, and permissions.
- Workflow name, artifact name, and artifact path.
- README title, installation instructions, command list, requirements, and JAR filename.
- Changelog product references.

Do not leave template identifiers in a release build.

## 2. Recommended structure

```text
plugin/
├── .github/workflows/build.yml
├── docs/
├── src/main/java/corp/prime/<plugin>/
├── src/main/resources/
│   ├── plugin.yml
│   └── config.yml
├── CHANGELOG.md
├── PRIME_DEVELOPMENT_STANDARD.md
├── README.md
└── pom.xml
```

Add folders only when the implementation needs them. Keep classes focused and separate commands, services, listeners, configuration, storage, and integrations where appropriate.

## 3. Maven and dependencies

- Use Java 21 and Maven.
- Keep Paper API in `provided` scope.
- Do not shade Bukkit/Paper or PrimeAPI into the plugin JAR.
- Add PrimeAPI as an optional dependency only when consuming a real public contract.
- Keep optional integrations optional and provide a standalone fallback whenever feasible.
- Pin explicit dependency versions; do not use guessed tags.

## 4. Plugin descriptor

Keep `plugin.yml` synchronized with Maven metadata. Declare commands, aliases, permissions, defaults, and descriptions. Use `softdepend` only for integrations that are actually implemented. Do not set `folia-supported: true` until Folia scheduling and thread-safety have been implemented and tested.

## 5. Implementation checklist

- [ ] Define the single authoritative owner for each feature/capability.
- [ ] Keep core functionality independent of optional integrations.
- [ ] Validate configuration on startup and explain invalid values.
- [ ] Ensure commands check permissions and validate arguments.
- [ ] Implement useful tab completion.
- [ ] Provide help and version/about output.
- [ ] Follow PRIME color semantics: enabled green, disabled red, neutral yellow/white, errors red only.
- [ ] Log actionable diagnostics; never swallow unexpected exceptions.
- [ ] Unregister listeners, tasks, services, and resources on disable.
- [ ] Preserve existing user configuration during updates.
- [ ] Document compatibility and limitations accurately.

## 6. CI and local build

GitHub Actions runs:

```bash
mvn -B -ntp clean verify
```

Locally, use the same command from the repository root. CI uploads the built JAR as an artifact. A green CI run proves the automated build passed; it does not replace testing on a live server.

## 7. Release checklist

- [ ] Review and complete `Unreleased` in `CHANGELOG.md`.
- [ ] Update version in Maven and `plugin.yml` together.
- [ ] Verify README, permissions, commands, configuration, and compatibility matrix.
- [ ] Build from a clean checkout.
- [ ] Test on the declared Paper baseline.
- [ ] Test optional integrations both present and absent.
- [ ] Test permissions, command edge cases, tab completion, and output colors.
- [ ] Check enable/disable/reload lifecycle where supported.
- [ ] Review console logs for actionable errors and warning noise.
- [ ] Create a tag and GitHub Release only after checks pass.
- [ ] Attach the final JAR and concise release notes.

## 8. PrimeDev contacts

- VK: https://vk.ru/pro100_3abei
- Telegram: https://t.me/pro100_3abei
- Discord server: https://discord.gg/hy5MCU4pa
- Discord username: `assamy_`
