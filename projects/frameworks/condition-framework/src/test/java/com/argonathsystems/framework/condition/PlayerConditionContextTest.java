package com.argonathsystems.framework.condition;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for PlayerConditionContext.
 */
class PlayerConditionContextTest {

    @Nested
    @DisplayName("Builder")
    class BuilderTests {

        @Test
        @DisplayName("should build context with all properties")
        void shouldBuildWithAllProperties() {
            UUID playerId = UUID.randomUUID();
            Instant timestamp = Instant.now();

            PlayerConditionContext context = PlayerConditionContext.builder(playerId)
                .withTimestamp(timestamp)
                .withLevel(50)
                .withZone("castle")
                .withBiome("forest")
                .withWorld("overworld")
                .withPosition(100.5, 64.0, 200.5)
                .withPermission("admin")
                .withPermission("vip")
                .withFlag("completed_tutorial", true)
                .withItem("sword", 1)
                .withItem("potion", 5)
                .withCurrency("gold", 1000L)
                .withPlaytimeHours(100)
                .withData("customKey", "customValue")
                .build();

            assertThat(context.getPlayerId()).isEqualTo(playerId);
            assertThat(context.getTimestamp()).isEqualTo(timestamp);
            assertThat(context.getLevel()).isEqualTo(50);
            assertThat(context.getCurrentZone()).isEqualTo("castle");
            assertThat(context.getCurrentBiome()).isEqualTo("forest");
            assertThat(context.getCurrentWorld()).isEqualTo("overworld");
            assertThat(context.getPosX()).isEqualTo(100.5);
            assertThat(context.getPosY()).isEqualTo(64.0);
            assertThat(context.getPosZ()).isEqualTo(200.5);
            assertThat(context.getPermissions()).containsExactlyInAnyOrder("admin", "vip");
            assertThat(context.hasPermission("admin")).isTrue();
            assertThat(context.hasFlag("completed_tutorial")).isTrue();
            assertThat(context.getItemCount("sword")).isEqualTo(1);
            assertThat(context.getItemCount("potion")).isEqualTo(5);
            assertThat(context.getCurrency("gold")).isEqualTo(1000L);
            assertThat(context.getPlaytimeHours()).isEqualTo(100);
            assertThat(context.getData("customKey", String.class)).contains("customValue");
        }

        @Test
        @DisplayName("should have sensible defaults")
        void shouldHaveSensibleDefaults() {
            UUID playerId = UUID.randomUUID();
            PlayerConditionContext context = PlayerConditionContext.builder(playerId).build();

            assertThat(context.getPlayerId()).isEqualTo(playerId);
            assertThat(context.getTimestamp()).isNotNull();
            assertThat(context.getLevel()).isEqualTo(1);
            assertThat(context.getCurrentZone()).isEmpty();
            assertThat(context.getCurrentBiome()).isEmpty();
            assertThat(context.getCurrentWorld()).isEmpty();
            assertThat(context.getPermissions()).isEmpty();
            assertThat(context.getFlags()).isEmpty();
            assertThat(context.getPlaytimeHours()).isEqualTo(0);
        }
    }

    @Nested
    @DisplayName("Permission Checks")
    class PermissionChecks {

        @Test
        @DisplayName("hasPermission should return true for granted permissions")
        void hasPermissionShouldReturnTrue() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withPermissions(Set.of("admin", "moderator"))
                .build();

            assertThat(context.hasPermission("admin")).isTrue();
            assertThat(context.hasPermission("moderator")).isTrue();
            assertThat(context.hasPermission("user")).isFalse();
        }
    }

    @Nested
    @DisplayName("Item Checks")
    class ItemChecks {

        @Test
        @DisplayName("hasItem should check item count")
        void hasItemShouldCheckCount() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withItem("sword", 2)
                .build();

            assertThat(context.hasItem("sword", 1)).isTrue();
            assertThat(context.hasItem("sword", 2)).isTrue();
            assertThat(context.hasItem("sword", 3)).isFalse();
            assertThat(context.hasItem("shield", 1)).isFalse();
        }

        @Test
        @DisplayName("getItemCount should return 0 for unknown items")
        void getItemCountShouldReturnZeroForUnknown() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID()).build();

            assertThat(context.getItemCount("unknown")).isEqualTo(0);
        }
    }

    @Nested
    @DisplayName("Currency Checks")
    class CurrencyChecks {

        @Test
        @DisplayName("hasCurrency should check amount")
        void hasCurrencyShouldCheckAmount() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withCurrency("gold", 500L)
                .build();

            assertThat(context.hasCurrency("gold", 100L)).isTrue();
            assertThat(context.hasCurrency("gold", 500L)).isTrue();
            assertThat(context.hasCurrency("gold", 501L)).isFalse();
            assertThat(context.hasCurrency("silver", 1L)).isFalse();
        }
    }

    @Nested
    @DisplayName("Flag Checks")
    class FlagChecks {

        @Test
        @DisplayName("hasFlag should check boolean flags")
        void hasFlagShouldCheckBooleanFlags() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withFlag("completed", true)
                .withFlag("failed", false)
                .withFlag("stringFlag", "value")
                .build();

            assertThat(context.hasFlag("completed")).isTrue();
            assertThat(context.hasFlag("failed")).isFalse();
            assertThat(context.hasFlag("stringFlag")).isFalse(); // Not a boolean
            assertThat(context.hasFlag("unknown")).isFalse();
        }

        @Test
        @DisplayName("getFlag should return optional value")
        void getFlagShouldReturnOptional() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withFlag("score", 100)
                .build();

            assertThat(context.getFlag("score")).contains(100);
            assertThat(context.getFlag("unknown")).isEmpty();
        }
    }

    @Nested
    @DisplayName("Distance Calculations")
    class DistanceCalculations {

        @Test
        @DisplayName("distanceTo should calculate 3D distance")
        void distanceToShouldCalculate3D() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withPosition(0, 0, 0)
                .build();

            assertThat(context.distanceTo(3, 4, 0)).isCloseTo(5.0, org.assertj.core.data.Offset.offset(0.001));
            assertThat(context.distanceTo(0, 0, 0)).isEqualTo(0.0);
        }

        @Test
        @DisplayName("isNear should check radius")
        void isNearShouldCheckRadius() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withPosition(0, 0, 0)
                .build();

            assertThat(context.isNear(3, 4, 0, 5.0)).isTrue();  // Exactly at boundary
            assertThat(context.isNear(3, 4, 0, 6.0)).isTrue();  // Inside
            assertThat(context.isNear(3, 4, 0, 4.0)).isFalse(); // Outside
        }
    }

    @Nested
    @DisplayName("Additional Data")
    class AdditionalData {

        @Test
        @DisplayName("getData should return typed values")
        void getDataShouldReturnTypedValues() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withData("string", "hello")
                .withData("number", 42)
                .withData("list", java.util.List.of(1, 2, 3))
                .build();

            assertThat(context.getData("string", String.class)).contains("hello");
            assertThat(context.getData("number", Integer.class)).contains(42);
            assertThat(context.getData("string", Integer.class)).isEmpty(); // Wrong type
            assertThat(context.getData("unknown", String.class)).isEmpty();
        }

        @Test
        @DisplayName("hasData should check existence")
        void hasDataShouldCheckExistence() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withData("key", "value")
                .build();

            assertThat(context.hasData("key")).isTrue();
            assertThat(context.hasData("unknown")).isFalse();
        }

        @Test
        @DisplayName("getDataOrDefault should return default for missing")
        void getDataOrDefaultShouldReturnDefault() {
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID()).build();

            assertThat(context.getDataOrDefault("missing", String.class, "default")).isEqualTo("default");
        }
    }
}
