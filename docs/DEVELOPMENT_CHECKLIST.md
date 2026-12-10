# PRIME plugin development checklist

Use this checklist when turning this starter into a real plugin. Remove items that do not apply, and document justified exceptions.

## Repository setup

- [ ] Create the product repository from this template.
- [ ] Rename the Maven artifact, Java package, main class, plugin descriptor, and artifact name.
- [ ] Set the product version consistently in `pom.xml` and `plugin.yml`.
- [ ] Replace the template README with complete product documentation.
- [ ] Decide on a project license before adding a LICENSE file; do not imply a license that has not been chosen.

## Implementation

- [ ] Keep core functionality independent of optional integrations.
- [ ] Give each shared capability one authoritative owner.
- [ ] Add PrimeAPI only when consuming a real published contract; keep it optional and `provided` by default.
- [ ] Validate configuration and report the exact invalid key and fallback.
- [ ] Register and unregister listeners, tasks, services, and resources correctly.
- [ ] Do not catch and ignore exceptions.
- [ ] Add help, version/about, permissions, and tab completion for implemented commands.
- [ ] Apply PRIME message color semantics from the development standard.

## Compatibility

- [ ] Build against Java 21 and the declared Paper API baseline.
- [ ] Test on the declared Paper version.
- [ ] Test Purpur or Spigot only if advertised as supported.
- [ ] Do not claim Folia support without correct scheduler and thread-safety implementation and real testing.
- [ ] Test behavior when optional plugins are absent or fail to initialize.

## Before publishing

- [ ] Review and clear the accumulated `Unreleased` entries into the release section.
- [ ] Run `mvn -B -ntp clean verify` from a clean checkout.
- [ ] Confirm metadata, README, changelog, and JAR versions match.
- [ ] Test commands, permissions, tab completion, configuration, lifecycle, and error paths on a server.
- [ ] Inspect console output for actionable diagnostics and repeated warnings.
- [ ] Attach the verified JAR to the GitHub Release.
- [ ] Publish concise release notes based on the changelog.

A successful CI run confirms the automated build passed; it does not replace runtime server testing.
