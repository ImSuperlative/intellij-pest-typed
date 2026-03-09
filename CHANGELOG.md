<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# Pest Typed Changelog

## [Unreleased]

## [0.1.0]
### Added
- Type resolution through full `expect()` chains and `HigherOrderExpectation`
- Closure parameter inference for `scoped()`, `each()`, and `sequence()`
- Impossible assertion inspection — warns when an assertion can never pass
- Custom expectation support via `expect()->extend()` with optional `@pest-type` narrowing
