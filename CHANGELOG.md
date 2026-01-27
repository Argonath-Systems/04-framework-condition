# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

### Changed

### Deprecated

### Removed

### Fixed

### Security

## [2.0.0] - 2026-01-27

### Added
- Type-safe convenience methods: `getDataString()`, `getDataInt()`, `getFlagString()`, `getFlagInt()` returning `Optional<T>`
- Builder convenience methods: `withFlagBool()`, `withFlagString()`, `withDataString()`, `withDataInt()`
- YAML conversion helper in `ConditionSerializer` for has_variable condition

### Changed
- **BREAKING**: `ConditionContext.getData()` now returns `Optional<DataValue>` instead of generic `Optional<T>`
- **BREAKING**: `PlayerConditionContext.flags` changed from `Map<String, Object>` to `Map<String, DataValue>`
- **BREAKING**: `PlayerConditionContext.additionalData` changed from `Map<String, Object>` to `Map<String, DataValue>`
- **BREAKING**: `HasVariableCondition.expectedValue` changed from Object to DataValue
- Updated all test files to use type-safe builder methods

### Removed
- **BREAKING**: Generic type parameter from `getData(String key, Class<T> type)` method
- **BREAKING**: `getDataOrDefault()` method (replaced with `Optional` pattern)

## [1.0.0] - 2026-01-25

### Added
- Initial release
- Core functionality implemented
- Documentation and examples
- Build system configured

[Unreleased]: https://github.com/Argonath-Systems/04-framework-condition/compare/v1.0.0...HEAD
[1.0.0]: https://github.com/Argonath-Systems/04-framework-condition/releases/tag/v1.0.0
