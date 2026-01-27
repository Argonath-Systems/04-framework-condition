package com.argonathsystems.framework.condition.serialization;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Unit tests for ConditionSerializer.
 */
class ConditionSerializerTest {

    private ConditionSerializer<PlayerConditionContext> serializer;
    private PlayerConditionContext context;

    @BeforeEach
    void setUp() {
        serializer = ConditionSerializer.forPlayerContext();
        context = PlayerConditionContext.builder(UUID.randomUUID())
            .withLevel(25)
            .withZone("dungeon")
            .withItem("key", 2)
            .withCurrency("gold", 500L)
            .withFlagBool("tutorial_complete", true)
            .build();
    }

    @Nested
    @DisplayName("Deserialization")
    class Deserialization {

        @Test
        @DisplayName("should deserialize has_level condition")
        void shouldDeserializeHasLevel() {
            Map<String, Object> config = Map.of(
                "type", "has_level",
                "min_level", 20
            );

            Condition<PlayerConditionContext> condition = serializer.deserialize(config);

            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should deserialize in_zone condition")
        void shouldDeserializeInZone() {
            Map<String, Object> config = Map.of(
                "type", "in_zone",
                "zone_id", "dungeon"
            );

            Condition<PlayerConditionContext> condition = serializer.deserialize(config);

            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should deserialize has_item condition")
        void shouldDeserializeHasItem() {
            Map<String, Object> config = Map.of(
                "type", "has_item",
                "item_id", "key",
                "count", 1
            );

            Condition<PlayerConditionContext> condition = serializer.deserialize(config);

            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should deserialize has_flag condition")
        void shouldDeserializeHasFlag() {
            Map<String, Object> config = Map.of(
                "type", "has_flag",
                "flag", "tutorial_complete"
            );

            Condition<PlayerConditionContext> condition = serializer.deserialize(config);

            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should deserialize all composite condition")
        void shouldDeserializeAllCondition() {
            Map<String, Object> config = Map.of(
                "type", "all",
                "conditions", List.of(
                    Map.of("type", "has_level", "min_level", 20),
                    Map.of("type", "in_zone", "zone_id", "dungeon")
                )
            );

            Condition<PlayerConditionContext> condition = serializer.deserialize(config);

            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should deserialize any composite condition")
        void shouldDeserializeAnyCondition() {
            Map<String, Object> config = Map.of(
                "type", "any",
                "conditions", List.of(
                    Map.of("type", "has_level", "min_level", 100), // fails
                    Map.of("type", "in_zone", "zone_id", "dungeon") // passes
                )
            );

            Condition<PlayerConditionContext> condition = serializer.deserialize(config);

            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("should deserialize not condition")
        void shouldDeserializeNotCondition() {
            Map<String, Object> config = Map.of(
                "type", "not",
                "condition", Map.of("type", "has_level", "min_level", 100)
            );

            Condition<PlayerConditionContext> condition = serializer.deserialize(config);

            assertThat(condition.evaluate(context)).isTrue(); // NOT(false) = true
        }

        @Test
        @DisplayName("should deserialize always/never conditions")
        void shouldDeserializeAlwaysNever() {
            Map<String, Object> alwaysConfig = Map.of("type", "always");
            Map<String, Object> neverConfig = Map.of("type", "never");

            assertThat(serializer.deserialize(alwaysConfig).evaluate(context)).isTrue();
            assertThat(serializer.deserialize(neverConfig).evaluate(context)).isFalse();
        }
    }

    @Nested
    @DisplayName("Error Handling")
    class ErrorHandling {

        @Test
        @DisplayName("should throw for unknown type")
        void shouldThrowForUnknownType() {
            Map<String, Object> config = Map.of("type", "unknown_type");

            assertThatThrownBy(() -> serializer.deserialize(config))
                .isInstanceOf(ConditionParseException.class)
                .hasMessageContaining("unknown_type");
        }

        @Test
        @DisplayName("should throw for missing type")
        void shouldThrowForMissingType() {
            Map<String, Object> config = Map.of("min_level", 20);

            assertThatThrownBy(() -> serializer.deserialize(config))
                .isInstanceOf(ConditionParseException.class)
                .hasMessageContaining("type");
        }

        @Test
        @DisplayName("should throw for missing required field")
        void shouldThrowForMissingRequiredField() {
            Map<String, Object> config = Map.of("type", "has_level");

            assertThatThrownBy(() -> serializer.deserialize(config))
                .isInstanceOf(ConditionParseException.class)
                .hasMessageContaining("min_level");
        }
    }

    @Nested
    @DisplayName("Custom Registration")
    class CustomRegistration {

        @Test
        @DisplayName("should support custom condition types")
        void shouldSupportCustomConditionTypes() {
            serializer.register("custom", config -> ctx -> true);

            Map<String, Object> config = Map.of("type", "custom");
            Condition<PlayerConditionContext> condition = serializer.deserialize(config);

            assertThat(condition.evaluate(context)).isTrue();
        }
    }
}
