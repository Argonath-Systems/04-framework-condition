# Implementation Plan: Condition Framework

**Module**: `04-framework-condition`  
**Generated**: 2026-01-29  
**Architect**: HytaleArchitect  
**Specification Coverage**: SF-ARCHITECTURE-003 (SF-03: Condition Framework)

---

## Executive Summary

The Condition Framework is a platform-agnostic, composable condition evaluation library used by quests, NPCs, loot tables, and other gameplay systems. The module has **successfully migrated to Accessor API v2.0.0** using `DataValue` types, but the **IMPLEMENTATION_TRACKING.md is significantly inaccurate** - claiming conditions exist that are not implemented. The module is generally well-architected with no Hytale imports, no TODO/FIXME markers, and clean code, but several spec-defined conditions are missing.

---

## Critical Issues Found

### Violations (MUST FIX)

| ID | Location | Type | Description | Severity |
|----|----------|------|-------------|----------|
| V-001 | `IMPLEMENTATION_TRACKING.md` | Documentation Inaccuracy | Claims 20 condition types but only 19 exist. Claims ScriptCondition, XorCondition exist - they don't. | 🟡 MEDIUM |
| V-002 | `IMPLEMENTATION_TRACKING.md` | Documentation Inaccuracy | Claims conditions exist that are NOT implemented: HasQuestCondition, HasAchievementCondition, IsRaceCondition, IsFactionCondition, WeatherCondition, HealthPercentCondition, HasBuffCondition, InCombatCondition, CooldownReadyCondition, ScriptCondition | 🔴 CRITICAL |
| V-003 | `ConditionFactory.java:22` | Interface Design | `ConditionFactory.create()` accepts `Map<String, Object>` - raw Object usage. However, this is acceptable for YAML deserialization layer since conversion happens in `ConditionSerializer.convertObjectToDataValue()` | 🟢 ACCEPTABLE |

### Technical Debt

| ID | Location | Type | Description | Priority |
|----|----------|------|-------------|----------|
| TD-001 | `ConditionSerializer.java` | Missing Conditions | `DateRangeCondition` and `DayOfWeekCondition` exist in code but are NOT registered in `registerDefaults()` | 🟡 MEDIUM |
| TD-002 | Multiple files | Missing Documentation | Several condition classes lack proper package-level Javadoc | 🟢 LOW |
| TD-003 | `pom.xml` | Enforcer Rules | Enforcer bannedDependencies `excludes` is empty - should explicitly ban hytale deps | 🟢 LOW |

### TODO/FIXME/STUB Inventory

| Location | Type | Description | Action Required |
|----------|------|-------------|-----------------|
| - | - | **None found** | ✅ No action required |

---

## Requirements Traceability

### Specification Coverage

Based on **SF-ARCHITECTURE-003** (SF-03: Condition Framework):

| Spec ID | Requirement | Status | Implementation Location | Notes |
|---------|-------------|--------|-------------------------|-------|
| CF-001 | Core Condition Interface | ✅ COMPLETE | `Condition.java` | Full implementation with composition |
| CF-001 | Composition methods (and/or/not) | ✅ COMPLETE | `Condition.java`, `composite/*` | All working |
| CF-001 | Static factories (always/never/all/any) | ✅ COMPLETE | `Condition.java` | Tested |
| CF-002 | HasLevel | ✅ COMPLETE | `builtin/HasLevelCondition.java` | |
| CF-002 | HasPermission | ✅ COMPLETE | `builtin/HasPermissionCondition.java` | |
| CF-002 | HasPlaytime | ✅ COMPLETE | `builtin/HasPlaytimeCondition.java` | |
| CF-002 | IsInGroup | ✅ COMPLETE | `builtin/IsInGroupCondition.java` | |
| CF-002 | HasItem | ✅ COMPLETE | `builtin/HasItemCondition.java` | |
| CF-002 | HasItemTag | ✅ COMPLETE | `builtin/HasItemTagCondition.java` | |
| CF-002 | HasEmptySlots | ✅ COMPLETE | `builtin/HasEmptySlotsCondition.java` | |
| CF-002 | HasCurrency | ✅ COMPLETE | `builtin/HasCurrencyCondition.java` | |
| CF-002 | InZone | ✅ COMPLETE | `builtin/InZoneCondition.java` | |
| CF-002 | InBiome | ✅ COMPLETE | `builtin/InBiomeCondition.java` | |
| CF-002 | NearLocation | ✅ COMPLETE | `builtin/NearLocationCondition.java` | |
| CF-002 | InWorld | ✅ COMPLETE | `builtin/InWorldCondition.java` | |
| CF-002 | TimeOfDay | ✅ COMPLETE | `builtin/TimeOfDayCondition.java` | |
| CF-002 | DayOfWeek | ⚠️ PARTIAL | `builtin/DayOfWeekCondition.java` | Exists but NOT registered |
| CF-002 | DateRange | ⚠️ PARTIAL | `builtin/DateRangeCondition.java` | Exists but NOT registered |
| CF-002 | HasFlag | ✅ COMPLETE | `builtin/HasFlagCondition.java` | |
| CF-002 | HasVariable | ✅ COMPLETE | `builtin/HasVariableCondition.java` | DataValue compliant |
| CF-002 | Cooldown | ✅ COMPLETE | `builtin/CooldownCondition.java` | |
| CF-002 | Chance | ✅ COMPLETE | `builtin/ChanceCondition.java` | |
| CF-002 | **Script** | ❌ NOT IMPLEMENTED | - | Spec requires custom script evaluation |
| CF-003 | ConditionContext | ✅ COMPLETE | `ConditionContext.java` | DataValue compliant |
| CF-003 | PlayerConditionContext | ✅ COMPLETE | `PlayerConditionContext.java` | Full builder, DataValue maps |
| CF-004 | YAML/JSON Serialization | ✅ COMPLETE | `serialization/*` | Factory pattern |
| CF-005 | Debug Mode & Tracing | ✅ COMPLETE | `debug/*` | EvaluationTrace, pretty printing |

### Orphan Implementations (No Specification)

| Location | Description | Proposed Action |
|----------|-------------|-----------------|
| `Conditions.java` | Fluent factory utility class | ✅ ACCEPTABLE - convenience API |
| `composite/CompositeCondition.java` | Interface for composite conditions | ✅ ACCEPTABLE - infrastructure |

### Missing Implementations (Spec Not Implemented)

| Spec ID | Requirement | Gap Description | Priority |
|---------|-------------|-----------------|----------|
| CF-002 | Script Condition | Custom JavaScript/script evaluation not implemented | 🟡 MEDIUM (roadmap v1.2.0) |
| Config | Caching configuration | `cache_evaluations`, `cache_ttl_seconds` from spec config not implemented | 🟡 MEDIUM (roadmap v1.1.0) |
| Config | Performance limits | `max_condition_depth`, `max_conditions_per_composite` not implemented | 🟢 LOW |

---

## Accessor v2.0.0 Migration

### Required Changes

| Location | Current Type | Target Type | Migration Notes |
|----------|--------------|-------------|-----------------|
| ✅ Already done | `Map<String, Object>` | `Map<String, DataValue>` | `PlayerConditionContext.flags` migrated |
| ✅ Already done | `Map<String, Object>` | `Map<String, DataValue>` | `PlayerConditionContext.additionalData` migrated |
| ✅ Already done | `Object expectedValue` | `DataValue expectedValue` | `HasVariableCondition` migrated |
| ✅ Already done | `Optional<T> getData()` | `Optional<DataValue> getData()` | `ConditionContext` migrated |

### Breaking Change Impact

**MIGRATION COMPLETE** - The module was successfully migrated to Accessor v2.0.0 in version 2.0.0 (2026-01-27). All `Object` type usages have been converted to `DataValue`. The `ConditionSerializer.convertObjectToDataValue()` method handles YAML/JSON raw objects at the deserialization boundary, which is the correct architectural pattern.

---

## HyUI Integration

**NOT APPLICABLE** - This module has no UI components. It is a pure logic library.

---

## Hytale SDK Integration

**NOT APPLICABLE** - This module is platform-agnostic by design.

### Architectural Compliance

| Check | Status | Notes |
|-------|--------|-------|
| No `import hytale.*` | ✅ PASS | Zero Hytale imports |
| No `import com.hypixel.hytale.*` | ✅ PASS | Zero platform imports |
| Uses Accessor API | ✅ PASS | `DataValue` from accessor-api |
| No platform-specific types | ✅ PASS | Pure Java types only |

---

## Implementation Phases

### Phase 1: Documentation Fixes [0.5 days]

| Task ID | Description | Files | Effort | Dependencies |
|---------|-------------|-------|--------|--------------|
| P1-001 | **Rewrite IMPLEMENTATION_TRACKING.md** to reflect actual state | `IMPLEMENTATION_TRACKING.md` | 2h | None |
| P1-002 | Update CHANGELOG.md with accurate v2.0.0 changes | `CHANGELOG.md` | 0.5h | None |

### Phase 2: Complete Condition Registration [0.5 days]

| Task ID | Description | Files | Effort | Dependencies |
|---------|-------------|-------|--------|--------------|
| P2-001 | Register `DateRangeCondition` in serializer | `ConditionSerializer.java` | 0.5h | None |
| P2-002 | Register `DayOfWeekCondition` in serializer | `ConditionSerializer.java` | 0.5h | None |
| P2-003 | Add unit tests for newly registered conditions | `serialization/ConditionSerializerTest.java` | 1h | P2-001, P2-002 |

### Phase 3: Composite Enhancement [0.5 days]

| Task ID | Description | Files | Effort | Dependencies |
|---------|-------------|-------|--------|--------------|
| P3-001 | Implement `XorCondition` (exactly one true) | `composite/XorCondition.java` | 1h | None |
| P3-002 | Register XOR in serializer | `ConditionSerializer.java` | 0.25h | P3-001 |
| P3-003 | Add XOR unit tests | `ConditionTest.java` | 0.5h | P3-001 |

### Phase 4: Testing & Validation [0.5 days]

| Task ID | Description | Files | Effort | Dependencies |
|---------|-------------|-------|--------|--------------|
| P4-001 | Run full test suite | - | 0.5h | P2, P3 |
| P4-002 | Verify build passes | - | 0.25h | P4-001 |
| P4-003 | Update version to 2.1.0 | `pom.xml`, `CHANGELOG.md` | 0.25h | P4-002 |

### Phase 5: Future Enhancements (OPTIONAL - Roadmap v1.1.0+) [2-3 days]

| Task ID | Description | Files | Effort | Dependencies |
|---------|-------------|-------|--------|--------------|
| P5-001 | Implement condition evaluation caching | New: `cache/ConditionCache.java` | 4h | None |
| P5-002 | Implement ScriptCondition (v1.2.0 roadmap) | `builtin/ScriptCondition.java` | 8h | None |
| P5-003 | Add max depth/composite limits | `ConditionSerializer.java` | 2h | None |

---

## Estimated Timeline

| Phase | Duration | Start Condition |
|-------|----------|-----------------|
| Phase 1: Documentation Fixes | 0.5 days | Immediate |
| Phase 2: Complete Registration | 0.5 days | After Phase 1 |
| Phase 3: XOR Composite | 0.5 days | Parallel with Phase 2 |
| Phase 4: Testing & Validation | 0.5 days | After Phase 2, 3 |
| **Total (Required)** | **1.5-2 days** | - |
| Phase 5: Future (Optional) | 2-3 days | After v2.1.0 release |

---

## Dependencies & Blockers

### Upstream Dependencies

| Module | Version Required | Status | Notes |
|--------|------------------|--------|-------|
| `02-framework-accessor` | v2.0.0+ | ✅ SATISFIED | Already using DataValue |
| `02-framework-core` | v2.1.0+ | ✅ SATISFIED | Logger, utilities |

### Downstream Impact

Modules that depend on `04-framework-condition`:

| Module | Impact | Action Required |
|--------|--------|-----------------|
| `04-framework-npc` | Uses conditions for dialogue | Will benefit from new conditions |
| `05-framework-quest` | Uses conditions for prerequisites | Will benefit from new conditions |
| `06-mod-dungeons-raids` | Uses conditions for dungeon entry | Will benefit from XOR condition |
| `06-mod-loot-tables` | Uses conditions for loot drops | No impact |

### External Blockers

**None** - This module has no external blockers. It is self-contained.

---

## Validation Criteria

### Build Validation
- [x] `mvn clean compile` succeeds with zero errors
- [ ] `mvn test` passes all unit tests (needs verification)
- [x] No Hytale import leaks - VERIFIED CLEAN

### Architecture Validation
- [x] All `Object` usages migrated to appropriate types
- [x] No `return null;` without exception - VERIFIED CLEAN
- [x] All accessor interfaces properly implemented
- [x] Framework dependencies correctly used

### Specification Validation
- [ ] All spec requirements have implementations (19/21 - 90%)
- [x] All implementations trace to specs
- [x] Orphan implementations documented

---

## IMPLEMENTATION_TRACKING.md Corrections

The current `IMPLEMENTATION_TRACKING.md` is **inaccurate** and must be rewritten. Key corrections:

### False Claims (NOT Implemented):
- ❌ `HasQuestCondition` - NOT in codebase
- ❌ `HasAchievementCondition` - NOT in codebase
- ❌ `IsRaceCondition` - NOT in codebase
- ❌ `IsFactionCondition` - NOT in codebase
- ❌ `WeatherCondition` - NOT in codebase
- ❌ `HealthPercentCondition` - NOT in codebase
- ❌ `HasBuffCondition` - NOT in codebase
- ❌ `InCombatCondition` - NOT in codebase
- ❌ `CooldownReadyCondition` - NOT in codebase (we have `CooldownCondition`)
- ❌ `ScriptCondition` - NOT in codebase
- ❌ `XorCondition` - NOT in codebase

### Actually Implemented (19 builtin conditions):
1. ChanceCondition ✅
2. CooldownCondition ✅
3. DateRangeCondition ✅ (not registered)
4. DayOfWeekCondition ✅ (not registered)
5. HasCurrencyCondition ✅
6. HasEmptySlotsCondition ✅
7. HasFlagCondition ✅
8. HasItemCondition ✅
9. HasItemTagCondition ✅
10. HasLevelCondition ✅
11. HasPermissionCondition ✅
12. HasPlaytimeCondition ✅
13. HasVariableCondition ✅
14. InBiomeCondition ✅
15. InWorldCondition ✅
16. InZoneCondition ✅
17. IsInGroupCondition ✅
18. NearLocationCondition ✅
19. TimeOfDayCondition ✅

### Composite Conditions (5):
1. AllCondition ✅
2. AndCondition ✅
3. AnyCondition ✅
4. NotCondition ✅
5. OrCondition ✅

---

## HytaleModder Handoff Prompt

```
## Task: Implement Condition Framework Phase 2-4 Changes

### Context
The 04-framework-condition module requires minor fixes and enhancements:
1. The IMPLEMENTATION_TRACKING.md needs rewriting (P1-001)
2. DateRangeCondition and DayOfWeekCondition need to be registered in ConditionSerializer
3. XorCondition needs to be implemented

### Implementation Steps

#### Step 1: Rewrite IMPLEMENTATION_TRACKING.md
Replace the entire file with accurate tracking. Use the corrected information from this IMPLEMENTATION_PLAN.md.

#### Step 2: Register Missing Conditions
In `ConditionSerializer.java`, add to `registerDefaults()`:

```java
// Date/Time conditions (currently missing)
registry.register("date_range", config -> {
    String start = getRequiredString(config, "start_date");
    String end = getRequiredString(config, "end_date");
    return (Condition<C>) new DateRangeCondition(
        LocalDate.parse(start), LocalDate.parse(end));
});

registry.register("day_of_week", config -> {
    List<String> days = getRequiredStringList(config, "days");
    Set<DayOfWeek> daySet = days.stream()
        .map(d -> DayOfWeek.valueOf(d.toUpperCase()))
        .collect(Collectors.toSet());
    return (Condition<C>) new DayOfWeekCondition(daySet);
});
```

#### Step 3: Implement XorCondition
Create `composite/XorCondition.java` that returns true if exactly one child condition is true.

#### Step 4: Update CHANGELOG.md
Add entry for v2.1.0 with these changes.

### Acceptance Criteria
- [ ] `mvn clean compile` passes
- [ ] `mvn test` passes
- [ ] All 21 conditions registered in serializer
- [ ] XorCondition tests pass
- [ ] IMPLEMENTATION_TRACKING.md accurate
```

---

*Document generated by HytaleArchitect agent on 2026-01-29*
