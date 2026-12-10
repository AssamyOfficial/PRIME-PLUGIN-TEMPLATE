# PRIME Plugin Template

Official starter repository for new **PRIME / PrimeDev Minecraft plugins**.

**Baseline:** Java 21 · Maven · Paper API 1.20.6  
**Starter artifact:** `prime-template-1.0.0.jar`  
**Status:** reusable development template — not a production plugin release.

## Start a new plugin

1. On GitHub, use **Use this template** to create a new repository. If that button is unavailable, clone this repository and push it to a new repository.
2. Rename the Maven artifact, Java package, main class, plugin name, command roots, permissions, and JAR artifact pattern to match your product.
3. Update `pom.xml` and `src/main/resources/plugin.yml` together. Keep their version values synchronized.
4. Replace this README with product-specific installation, command, permission, configuration, compatibility, and support documentation.
5. Keep a working `Unreleased` section in `CHANGELOG.md`; do not publish a version for every commit.
6. Run `mvn -B -ntp clean verify` and test the JAR on a real Paper server before release.

> The starter plugin is intentionally minimal. It does not add commands, permissions, integrations, or runtime dependencies that a new product may not need.

## Included structure

```text
.
├── .github/workflows/build.yml
├── docs/DEVELOPMENT_CHECKLIST.md
├── src/main/java/corp/prime/template/PrimeTemplatePlugin.java
├── src/main/resources/config.yml
├── src/main/resources/plugin.yml
├── CHANGELOG.md
├── PRIME_DEVELOPMENT_STANDARD.md
├── README.md
└── pom.xml
```

## Build

Requirements: JDK 21 and Maven 3.9+.

```bash
mvn -B -ntp clean verify
```

The resulting starter JAR is `target/prime-template-1.0.0.jar`. GitHub Actions runs the same verification and uploads the JAR as a workflow artifact.

## PRIME standards

Read [PRIME_DEVELOPMENT_STANDARD.md](PRIME_DEVELOPMENT_STANDARD.md) before implementing product features. It defines shared color semantics, command conventions, support contacts, diagnostics, PrimeAPI integration policy, compatibility, and release requirements.

The current shared PrimeAPI contract is maintained in [AssamyOfficial/PrimeAPI](https://github.com/AssamyOfficial/PrimeAPI). PrimeAPI is **optional by default**: add it only when the plugin consumes a real public contract, keep it in Maven `provided` scope, and preserve standalone behavior.

## Support

- VK: https://vk.ru/pro100_3abei
- Telegram: https://t.me/pro100_3abei
- Discord server: https://discord.gg/hy5MCU4pa
- Discord username: `assamy_`

---

**PRIME DEVELOPMENT — Built by PrimeDev**
