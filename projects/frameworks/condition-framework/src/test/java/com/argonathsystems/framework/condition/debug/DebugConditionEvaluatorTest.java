package com.argonathsystems.framework.condition.debug;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.Conditions;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Unit tests for DebugConditionEvaluator and EvaluationTrace.
 */
class DebugConditionEvaluatorTest {

    private DebugConditionEvaluator<PlayerConditionContext> evaluator;
    private PlayerConditionContext context;

    @BeforeEach
    void setUp() {
        evaluator = new DebugConditionEvaluator<>();
        context = PlayerConditionContext.builder(UUID.randomUUID())
            .withLevel(25)
            .withItem("key", 1)
            .withZone("dungeon")
            .build();
    }

    @Nested
    @DisplayName("Evaluation")
    class EvaluationTests {

        @Test
        @DisplayName("should capture result for simple condition")
        void shouldCaptureResultForSimpleCondition() {
            Condition<PlayerConditionContext> condition = Conditions.hasLevel(20);

            EvaluationTrace trace = evaluator.evaluate(condition, context);

            assertThat(trace.getResult()).isTrue();
            assertThat(trace.getConditionType()).isEqualTo("has_level");
            assertThat(trace.getDurationNanos()).isGreaterThan(0);
        }

        @Test
        @DisplayName("should capture children for composite condition")
        void shouldCaptureChildrenForCompositeCondition() {
            Condition<PlayerConditionContext> condition = Conditions.hasLevel(20)
                .and(Conditions.inZone("dungeon"));

            EvaluationTrace trace = evaluator.evaluate(condition, context);

            assertThat(trace.getResult()).isTrue();
            assertThat(trace.hasChildren()).isTrue();
            assertThat(trace.getChildren()).hasSize(2);
        }

        @Test
        @DisplayName("should capture nested composite conditions")
        void shouldCaptureNestedCompositeConditions() {
            Condition<PlayerConditionContext> condition = Conditions.hasLevel(20)
                .and(Conditions.inZone("dungeon").or(Conditions.inZone("castle")));

            EvaluationTrace trace = evaluator.evaluate(condition, context);

            assertThat(trace.getResult()).isTrue();
            assertThat(trace.getTotalConditionCount()).isGreaterThanOrEqualTo(3);
        }
    }

    @Nested
    @DisplayName("EvaluationTrace")
    class EvaluationTraceTests {

        @Test
        @DisplayName("toPrettyString should format trace")
        void toPrettyStringShouldFormatTrace() {
            Condition<PlayerConditionContext> condition = Conditions.hasLevel(20)
                .and(Conditions.hasItem("key", 1));

            EvaluationTrace trace = evaluator.evaluate(condition, context);
            String pretty = trace.toPrettyString();

            assertThat(pretty).contains("✓");
            assertThat(pretty).contains("ms");
        }

        @Test
        @DisplayName("should count total conditions")
        void shouldCountTotalConditions() {
            Condition<PlayerConditionContext> condition = Condition.all(java.util.List.of(
                Conditions.hasLevel(20),
                Conditions.inZone("dungeon"),
                Conditions.hasItem("key", 1)
            ));

            EvaluationTrace trace = evaluator.evaluate(condition, context);

            assertThat(trace.getTotalConditionCount()).isEqualTo(4); // 1 all + 3 children
        }

        @Test
        @DisplayName("should count failed conditions")
        void shouldCountFailedConditions() {
            Condition<PlayerConditionContext> condition = Condition.all(java.util.List.of(
                Conditions.hasLevel(100), // fails
                Conditions.inZone("castle"), // fails
                Conditions.hasItem("key", 1) // passes
            ));

            EvaluationTrace trace = evaluator.evaluate(condition, context);

            assertThat(trace.getFailedConditionCount()).isGreaterThanOrEqualTo(2);
        }

        @Test
        @DisplayName("getDurationMillis should convert correctly")
        void getDurationMillisShouldConvertCorrectly() {
            EvaluationTrace trace = new EvaluationTrace("test");
            trace.setDurationNanos(1_500_000); // 1.5ms

            assertThat(trace.getDurationMillis()).isCloseTo(1.5, org.assertj.core.data.Offset.offset(0.001));
        }
    }

    @Nested
    @DisplayName("EvaluationResult")
    class EvaluationResultTests {

        @Test
        @DisplayName("evaluateWithResult should return both result and trace")
        void evaluateWithResultShouldReturnBoth() {
            Condition<PlayerConditionContext> condition = Conditions.hasLevel(20);

            var evalResult = evaluator.evaluateWithResult(condition, context);

            assertThat(evalResult.result()).isTrue();
            assertThat(evalResult.trace()).isNotNull();
            assertThat(evalResult.trace().getResult()).isTrue();
        }
    }
}
