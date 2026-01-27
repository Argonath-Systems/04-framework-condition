package com.argonathsystems.framework.condition.builtin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Unit tests for built-in condition types.
 */
class BuiltinConditionsTest {

    @Nested
    @DisplayName("HasLevelCondition")
    class HasLevelConditionTests {

        @Test
        @DisplayName("should pass when level meets minimum")
        void shouldPassWhenLevelMeetsMinimum() {
            HasLevelCondition condition = new HasLevelCondition(20);
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withLevel(25)
                .build();
            
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should pass when level equals minimum")
        void shouldPassWhenLevelEqualsMinimum() {
            HasLevelCondition condition = new HasLevelCondition(20);
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withLevel(20)
                .build();
            
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should fail when level below minimum")
        void shouldFailWhenLevelBelowMinimum() {
            HasLevelCondition condition = new HasLevelCondition(20);
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withLevel(15)
                .build();
            
            assertThat(condition.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("should reject negative level")
        void shouldRejectNegativeLevel() {
            assertThatThrownBy(() -> new HasLevelCondition(-1))
                .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("HasPermissionCondition")
    class HasPermissionConditionTests {

        @Test
        @DisplayName("should pass when permission granted")
        void shouldPassWhenPermissionGranted() {
            HasPermissionCondition condition = new HasPermissionCondition("admin");
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withPermissions(Set.of("admin", "moderator"))
                .build();
            
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should fail when permission not granted")
        void shouldFailWhenPermissionNotGranted() {
            HasPermissionCondition condition = new HasPermissionCondition("admin");
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withPermissions(Set.of("user"))
                .build();
            
            assertThat(condition.evaluate(context)).isFalse();
        }
    }

    @Nested
    @DisplayName("HasItemCondition")
    class HasItemConditionTests {

        @Test
        @DisplayName("should pass when item count sufficient")
        void shouldPassWhenItemCountSufficient() {
            HasItemCondition condition = new HasItemCondition("potion", 3);
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withItem("potion", 5)
                .build();
            
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should fail when item count insufficient")
        void shouldFailWhenItemCountInsufficient() {
            HasItemCondition condition = new HasItemCondition("potion", 3);
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withItem("potion", 2)
                .build();
            
            assertThat(condition.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("single-arg constructor should default to count 1")
        void singleArgShouldDefaultToOne() {
            HasItemCondition condition = new HasItemCondition("key");
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withItem("key", 1)
                .build();
            
            assertThat(condition.evaluate(context)).isTrue();
        }
    }

    @Nested
    @DisplayName("InZoneCondition")
    class InZoneConditionTests {

        @Test
        @DisplayName("should pass when in zone (case-insensitive)")
        void shouldPassWhenInZone() {
            InZoneCondition condition = new InZoneCondition("DUNGEON");
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withZone("dungeon")
                .build();
            
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should fail when not in zone")
        void shouldFailWhenNotInZone() {
            InZoneCondition condition = new InZoneCondition("dungeon");
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withZone("castle")
                .build();
            
            assertThat(condition.evaluate(context)).isFalse();
        }
    }

    @Nested
    @DisplayName("NearLocationCondition")
    class NearLocationConditionTests {

        @Test
        @DisplayName("should pass when within radius")
        void shouldPassWhenWithinRadius() {
            NearLocationCondition condition = new NearLocationCondition(100, 64, 200, 10);
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withPosition(105, 64, 200)
                .build();
            
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should fail when outside radius")
        void shouldFailWhenOutsideRadius() {
            NearLocationCondition condition = new NearLocationCondition(100, 64, 200, 10);
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withPosition(150, 64, 200)
                .build();
            
            assertThat(condition.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("should reject non-positive radius")
        void shouldRejectNonPositiveRadius() {
            assertThatThrownBy(() -> new NearLocationCondition(0, 0, 0, 0))
                .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("HasFlagCondition")
    class HasFlagConditionTests {

        @Test
        @DisplayName("should pass when flag is true")
        void shouldPassWhenFlagTrue() {
            HasFlagCondition condition = new HasFlagCondition("completed");
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withFlagBool("completed", true)
                .build();
            
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should fail when flag is false")
        void shouldFailWhenFlagFalse() {
            HasFlagCondition condition = new HasFlagCondition("completed");
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .withFlagBool("completed", false)
                .build();
            
            assertThat(condition.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("should fail when flag is missing")
        void shouldFailWhenFlagMissing() {
            HasFlagCondition condition = new HasFlagCondition("completed");
            
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID())
                .build();
            
            assertThat(condition.evaluate(context)).isFalse();
        }
    }

    @Nested
    @DisplayName("ChanceCondition")
    class ChanceConditionTests {

        @Test
        @DisplayName("probability 1.0 should always pass")
        void probabilityOneShouldAlwaysPass() {
            ChanceCondition<PlayerConditionContext> condition = new ChanceCondition<>(1.0);
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID()).build();
            
            // Run multiple times to ensure consistency
            for (int i = 0; i < 100; i++) {
                assertThat(condition.evaluate(context)).isTrue();
            }
        }

        @Test
        @DisplayName("probability 0.0 should always fail")
        void probabilityZeroShouldAlwaysFail() {
            ChanceCondition<PlayerConditionContext> condition = new ChanceCondition<>(0.0);
            PlayerConditionContext context = PlayerConditionContext.builder(UUID.randomUUID()).build();
            
            // Run multiple times to ensure consistency
            for (int i = 0; i < 100; i++) {
                assertThat(condition.evaluate(context)).isFalse();
            }
        }

        @Test
        @DisplayName("should reject invalid probability")
        void shouldRejectInvalidProbability() {
            assertThatThrownBy(() -> new ChanceCondition<>(-0.1))
                .isInstanceOf(IllegalArgumentException.class);
            
            assertThatThrownBy(() -> new ChanceCondition<>(1.1))
                .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("fromPercentage should convert correctly")
        void fromPercentageShouldConvert() {
            ChanceCondition<PlayerConditionContext> condition = ChanceCondition.fromPercentage(50.0);
            assertThat(condition.getProbability()).isEqualTo(0.5);
        }
    }
}
