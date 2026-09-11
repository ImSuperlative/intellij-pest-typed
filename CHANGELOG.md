<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# Pest Typed Changelog

## [Unreleased]
### Added
- Support for PhpStorm 2026.2 and 2026.3. The plugin no longer declares an upper IDE bound,
  so it stays installable in future PhpStorm releases.

### Fixed
- Custom expectations registered with `expect()->extend()` inside a closure passed to another
  method call are now found. Indexing previously stopped at the enclosing call, so those
  expectations were missing from completion and type narrowing. The index rebuilds on first
  launch after updating.

### Changed
- Updated the build toolchain: Gradle 9.7.1, Kotlin 2.4.20 and IntelliJ Platform Gradle
  Plugin 2.18.1.

## [0.1.2]
### Added
- SPX profile runner action for running Pest tests with profiling enabled
- Inlay hints for closure parameters in `scoped()`, `each()`, and `sequence()` chains

## [0.1.0]
### Added
- Type resolution through full `expect()` chains and `HigherOrderExpectation`
- Closure parameter inference for `scoped()`, `each()`, and `sequence()`
- Impossible assertion inspection — warns when an assertion can never pass
- Custom expectation support via `expect()->extend()` with optional `@pest-type` narrowing
