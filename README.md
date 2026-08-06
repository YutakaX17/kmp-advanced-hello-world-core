# KMP Advanced Hello World Core

Stable Kotlin Multiplatform contracts and platform-neutral infrastructure for
the Advanced Hello World mobile repository family.

This package deliberately contains no message feature behavior, Compose UI,
Android application entry point, or release signing configuration.

## Build

```bash
./gradlew check
./gradlew publishAllPublicationsToLocalRepository
```

## Publication

Tagged releases publish signed JVM, Android, multiplatform metadata, and test-kit
artifacts to GitHub Packages and attach an SPDX SBOM, checksums, and release
metadata to the GitHub Release. Consumers of GitHub Packages must authenticate
with a GitHub token that has `read:packages`.

Local composite substitution is for development only. Release and production
consumers must use an immutable published version.

## Repository family

- `compose-advanced-hello-world-core`
- `kmp-advanced-hello-world-messages`
- `compose-advanced-hello-world-messages`
- `android-advanced-hello-world`
