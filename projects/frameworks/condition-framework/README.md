# SF-03: Condition Framework

> Composable condition evaluation library for Hytale modders. **ZERO Hytale imports.**

---

## 📋 Overview

| Attribute | Value |
|-----------|-------|
| **Module ID** | `sf-condition-framework` |
| **Maven Artifact** | `com.lordofthetales.framework:condition-framework` |
| **License** | MIT |
| **Dependencies** | SF-01 Accessor API, SF-02 Core Library |
| **Java Version** | 25+ |

### Value Proposition

- **Composable**: Build complex conditions with AND/OR/NOT
- **Serializable**: Save/load conditions from YAML/JSON
- **Extensible**: Register custom condition types
- **Debuggable**: Trace mode shows evaluation path

---

## 🏗️ C4 Architecture

### C2: Container View

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                         SF-03: CONDITION FRAMEWORK                           │
├──────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌────────────────────────────────────────────────────────────────────────┐ │
│  │                         CORE INTERFACES                                │ │
│  │                                                                        │ │
│  │  ┌───────────────────────────────────────────────────────────────────┐│ │
│  │  │ Condition<C extends ConditionContext>                             ││ │
│  │  │                                                                   ││ │
│  │  │ + evaluate(C context): boolean                                    ││ │
│  │  │ + getDescription(): String                                        ││ │
│  │  │ + getType(): String                                               ││ │
│  │  │                                                                   ││ │
│  │  │ + and(Condition<C>): Condition<C>   // Composition               ││ │
│  │  │ + or(Condition<C>): Condition<C>                                  ││ │
│  │  │ + not(): Condition<C>                                             ││ │
│  │  │                                                                   ││ │
│  │  │ + static always(): Condition<C>     // Factories                 ││ │
│  │  │ + static never(): Condition<C>                                    ││ │
│  │  │ + static all(List): Condition<C>                                  ││ │
│  │  │ + static any(List): Condition<C>                                  ││ │
│  │  └───────────────────────────────────────────────────────────────────┘│ │
│  │                                                                        │ │
│  │  ┌───────────────────────────────────────────────────────────────────┐│ │
│  │  │ ConditionContext                                                  ││ │
│  │  │                                                                   ││ │
│  │  │ + getPlayerId(): UUID                                             ││ │
│  │  │ + getAccessorProvider(): AccessorProvider                         ││ │
│  │  │ + getParameter(String): Optional<Object>                          ││ │
│  │  └───────────────────────────────────────────────────────────────────┘│ │
│  └────────────────────────────────────────────────────────────────────────┘ │
│                                                                              │
│  ┌────────────────────────────────────────────────────────────────────────┐ │
│  │                      COMPOSITE CONDITIONS                              │ │
│  │                                                                        │ │
│  │  AndCondition<C>  │  OrCondition<C>  │  NotCondition<C>              │ │
│  │  AllCondition<C>  │  AnyCondition<C>                                  │ │
│  └────────────────────────────────────────────────────────────────────────┘ │
│                                                                              │
│  ┌────────────────────────────────────────────────────────────────────────┐ │
│  │                      BUILT-IN CONDITION TYPES                          │ │
│  │                                                                        │ │
│  │  PLAYER           │  INVENTORY        │  LOCATION                     │ │
│  │  ────────────     │  ───────────      │  ──────────                   │ │
│  │  HasLevel         │  HasItem          │  InZone                       │ │
│  │  HasPermission    │  HasItemTag       │  InBiome                      │ │
│  │  HasPlaytime      │  HasEmptySlots    │  NearLocation                 │ │
│  │  IsInGroup        │  HasCurrency      │  InWorld                      │ │
│  │                                                                        │ │
│  │  TIME             │  STATE            │  RANDOM                       │ │
│  │  ──────           │  ───────          │  ────────                     │ │
│  │  TimeOfDay        │  HasFlag          │  Chance                       │ │
│  │  DayOfWeek        │  HasVariable      │                               │ │
│  │  DateRange        │  Cooldown         │                               │ │
│  └────────────────────────────────────────────────────────────────────────┘ │
│                                                                              │
│  ┌────────────────────────────────────────────────────────────────────────┐ │
│  │                      SERIALIZATION & DEBUG                             │ │
│  │                                                                        │ │
│  │  ConditionRegistry   │  ConditionParser    │  ConditionEvaluator      │ │
│  │  (Type registration) │  (YAML/JSON parse)  │  (Debug/trace mode)      │ │
│  └────────────────────────────────────────────────────────────────────────┘ │
│                                                                              │
└──────────────────────────────────────────────────────────────────────────────┘
```

---

## 📦 Features

### Fluent Condition Building

```java
// Simple condition
Condition<PlayerContext> isHighLevel = new HasLevel(50);

// Composed conditions
Condition<PlayerContext> canAccessVIPShop = 
    new HasPermission("shop.vip")
        .or(new HasLevel(100))
        .and(new InZone("main_city"));

// Factory methods
Condition<PlayerContext> questRequirements = Condition.all(List.of(
    new HasLevel(30),
    new HasItem("quest_token", 1),
    new HasFlag("completed_tutorial")
));
```

### YAML Configuration

```yaml
# quest-requirements.yml
conditions:
  can-start-quest:
    type: all
    conditions:
      - type: has-level
        min-level: 30
      - type: has-item
        item-id: "quest:token"
        count: 1
      - type: any
        conditions:
          - type: has-flag
            flag: "completed_intro"
          - type: has-permission
            permission: "quest.skip_intro"
```

### Debug Trace Mode

```java
ConditionEvaluator evaluator = new ConditionEvaluator();
evaluator.setDebugMode(true);

ConditionResult result = evaluator.evaluate(condition, context);

// Output trace:
// [EVAL] AllCondition
//   ├─ [PASS] HasLevel(30): player level 45 >= 30
//   ├─ [FAIL] HasItem(quest_token, 1): has 0, needs 1
//   └─ [SKIP] HasFlag: short-circuited (already failed)
// [RESULT] FAIL - Missing quest_token
```

### Built-in Condition Types

| Category | Condition | Description | Parameters |
|----------|-----------|-------------|------------|
| **Player** | `HasLevel` | Player meets minimum level | `minLevel: int` |
| **Player** | `HasPermission` | Player has permission node | `permission: String` |
| **Player** | `HasPlaytime` | Player has X hours played | `minHours: int` |
| **Player** | `IsInGroup` | Player in permission group | `group: String` |
| **Inventory** | `HasItem` | Has item in inventory | `itemId: String, count: int` |
| **Inventory** | `HasItemTag` | Has item with tag | `tag: String, count: int` |
| **Inventory** | `HasEmptySlots` | Has N empty slots | `slots: int` |
| **Inventory** | `HasCurrency` | Has enough currency | `currency: String, amount: int` |
| **Location** | `InZone` | Player in named zone | `zoneId: String` |
| **Location** | `InBiome` | Player in biome type | `biome: String` |
| **Location** | `NearLocation` | Within radius of point | `x,y,z: double, radius: double` |
| **Location** | `InWorld` | Player in world/dimension | `world: String` |
| **Time** | `TimeOfDay` | Game time in range | `start: int, end: int` |
| **Time** | `DayOfWeek` | Real-world day | `days: List<DayOfWeek>` |
| **Time** | `DateRange` | Real-world date range | `start: LocalDate, end: LocalDate` |
| **State** | `HasFlag` | Player has boolean flag | `flag: String` |
| **State** | `HasVariable` | Variable comparison | `var: String, op: CompareOp, value: Object` |
| **State** | `Cooldown` | Cooldown has elapsed | `key: String, duration: Duration` |
| **Random** | `Chance` | Random chance | `probability: double (0.0-1.0)` |

---

## 📦 Package Structure

```
com.lordofthetales.framework.condition/
├── Condition.java                   # Core condition interface
├── ConditionContext.java            # Evaluation context interface
├── PlayerConditionContext.java      # Default player context
│
├── composite/
│   ├── AndCondition.java            # A AND B
│   ├── OrCondition.java             # A OR B
│   ├── NotCondition.java            # NOT A
│   ├── AllCondition.java            # All of [A, B, C]
│   └── AnyCondition.java            # Any of [A, B, C]
│
├── builtin/
│   ├── player/
│   │   ├── HasLevel.java
│   │   ├── HasPermission.java
│   │   ├── HasPlaytime.java
│   │   └── IsInGroup.java
│   │
│   ├── inventory/
│   │   ├── HasItem.java
│   │   ├── HasItemTag.java
│   │   ├── HasEmptySlots.java
│   │   └── HasCurrency.java
│   │
│   ├── location/
│   │   ├── InZone.java
│   │   ├── InBiome.java
│   │   ├── NearLocation.java
│   │   └── InWorld.java
│   │
│   ├── time/
│   │   ├── TimeOfDay.java
│   │   ├── DayOfWeek.java
│   │   └── DateRange.java
│   │
│   ├── state/
│   │   ├── HasFlag.java
│   │   ├── HasVariable.java
│   │   └── Cooldown.java
│   │
│   └── random/
│       └── Chance.java
│
├── registry/
│   └── ConditionRegistry.java       # Type registration
│
├── parser/
│   ├── ConditionParser.java         # Parse from config
│   └── ConditionSerializer.java     # Serialize to config
│
└── eval/
    ├── ConditionEvaluator.java      # Evaluation with debug
    └── ConditionResult.java         # Evaluation result with trace
```

---

## 🔧 Usage

### Maven Coordinates

```xml
<dependency>
    <groupId>com.lordofthetales.framework</groupId>
    <artifactId>condition-framework</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

### Quick Start

```bash
just build
just test
just install
```

---

## ⚠️ Hytale Integration Notes

The condition framework is **platform-agnostic**. It uses the Accessor API for all game queries:

```java
public class HasLevel implements Condition<PlayerContext> {
    private final int minLevel;
    
    @Override
    public boolean evaluate(PlayerContext context) {
        PlayerAccessor players = context.getAccessorProvider().getPlayerAccessor();
        int level = players.getLevel(context.getPlayerId());
        return level >= minLevel;
    }
}
```

The actual Hytale integration happens in the adapter layer:
- `HasLevel` calls `PlayerAccessor.getLevel()`
- `HytalePlayerAccessor` (in SA-01) implements this using Hytale ECS

---

## 📋 Implementation Checklist

### Core

- [ ] `Condition<C>` interface with composition
- [ ] `ConditionContext` interface
- [ ] `PlayerConditionContext` implementation

### Composite

- [ ] `AndCondition<C>`
- [ ] `OrCondition<C>`
- [ ] `NotCondition<C>`
- [ ] `AllCondition<C>`
- [ ] `AnyCondition<C>`

### Built-in Conditions (20+)

- [ ] Player: HasLevel, HasPermission, HasPlaytime, IsInGroup
- [ ] Inventory: HasItem, HasItemTag, HasEmptySlots, HasCurrency
- [ ] Location: InZone, InBiome, NearLocation, InWorld
- [ ] Time: TimeOfDay, DayOfWeek, DateRange
- [ ] State: HasFlag, HasVariable, Cooldown
- [ ] Random: Chance

### Infrastructure

- [ ] `ConditionRegistry`
- [ ] `ConditionParser` (YAML/JSON)
- [ ] `ConditionEvaluator` with debug mode

---

## 📚 Related Documentation

- [SF-03 Spec](../../specs/standalone-framework/SF-03-condition-framework.md) - Full specification
