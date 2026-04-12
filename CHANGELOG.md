<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# Pest Typed Changelog

## [Unreleased]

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
