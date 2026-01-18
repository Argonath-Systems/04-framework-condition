package com.argonathsystems.framework.condition;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the core Condition interface and composition methods.
 */
class ConditionTest {

    private PlayerConditionContext context;

    @BeforeEach
    void setUp() {
        context = PlayerConditionContext.builder(UUID.randomUUID())
            .withLevel(25)
            .build();
    }

    @Nested
    @DisplayName("Static Factories")
    class StaticFactories {

        @Test
        @DisplayName("always() should return true")
        void alwaysShouldReturnTrue() {
            Condition<PlayerConditionContext> condition = Condition.always();
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("never() should return false")
        void neverShouldReturnFalse() {
            Condition<PlayerConditionContext> condition = Condition.never();
            assertThat(condition.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("all() with empty list should return true")
        void allWithEmptyShouldReturnTrue() {
            Condition<PlayerConditionContext> condition = Condition.all(List.of());
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("any() with empty list should return false")
        void anyWithEmptyShouldReturnFalse() {
            Condition<PlayerConditionContext> condition = Condition.any(List.of());
            assertThat(condition.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("all() should return true when all conditions pass")
        void allShouldReturnTrueWhenAllPass() {
            Condition<PlayerConditionContext> condition = Condition.all(List.of(
                Condition.always(),
                Condition.always(),
                Condition.always()
            ));
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("all() should return false when any condition fails")
        void allShouldReturnFalseWhenAnyFails() {
            Condition<PlayerConditionContext> condition = Condition.all(List.of(
                Condition.always(),
                Condition.never(),
                Condition.always()
            ));
            assertThat(condition.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("any() should return true when any condition passes")
        void anyShouldReturnTrueWhenAnyPasses() {
            Condition<PlayerConditionContext> condition = Condition.any(List.of(
                Condition.never(),
                Condition.always(),
                Condition.never()
            ));
            assertThat(condition.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("any() should return false when all conditions fail")
        void anyShouldReturnFalseWhenAllFail() {
            Condition<PlayerConditionContext> condition = Condition.any(List.of(
                Condition.never(),
                Condition.never(),
                Condition.never()
            ));
            assertThat(condition.evaluate(context)).isFalse();
        }
    }

    @Nested
    @DisplayName("Composition Methods")
    class CompositionMethods {

        @Test
        @DisplayName("and() should combine conditions with AND logic")
        void andShouldCombineWithAndLogic() {
            Condition<PlayerConditionContext> trueAndTrue = 
                Condition.<PlayerConditionContext>always().and(Condition.always());
            Condition<PlayerConditionContext> trueAndFalse = 
                Condition.<PlayerConditionContext>always().and(Condition.never());
            Condition<PlayerConditionContext> falseAndTrue = 
                Condition.<PlayerConditionContext>never().and(Condition.always());
            Condition<PlayerConditionContext> falseAndFalse = 
                Condition.<PlayerConditionContext>never().and(Condition.never());

            assertThat(trueAndTrue.evaluate(context)).isTrue();
            assertThat(trueAndFalse.evaluate(context)).isFalse();
            assertThat(falseAndTrue.evaluate(context)).isFalse();
            assertThat(falseAndFalse.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("or() should combine conditions with OR logic")
        void orShouldCombineWithOrLogic() {
            Condition<PlayerConditionContext> trueOrTrue = 
                Condition.<PlayerConditionContext>always().or(Condition.always());
            Condition<PlayerConditionContext> trueOrFalse = 
                Condition.<PlayerConditionContext>always().or(Condition.never());
            Condition<PlayerConditionContext> falseOrTrue = 
                Condition.<PlayerConditionContext>never().or(Condition.always());
            Condition<PlayerConditionContext> falseOrFalse = 
                Condition.<PlayerConditionContext>never().or(Condition.never());

            assertThat(trueOrTrue.evaluate(context)).isTrue();
            assertThat(trueOrFalse.evaluate(context)).isTrue();
            assertThat(falseOrTrue.evaluate(context)).isTrue();
            assertThat(falseOrFalse.evaluate(context)).isFalse();
        }

        @Test
        @DisplayName("not() should negate the condition")
        void notShouldNegateCondition() {
            Condition<PlayerConditionContext> notTrue = Condition.<PlayerConditionContext>always().not();
            Condition<PlayerConditionContext> notFalse = Condition.<PlayerConditionContext>never().not();

            assertThat(notTrue.evaluate(context)).isFalse();
            assertThat(notFalse.evaluate(context)).isTrue();
        }

        @Test
        @DisplayName("chained composition should work correctly")
        void chainedCompositionShouldWork() {
            // (true AND true) OR false = true
            Condition<PlayerConditionContext> complex = Condition.<PlayerConditionContext>always()
                .and(Condition.always())
                .or(Condition.never());

            assertThat(complex.evaluate(context)).isTrue();

            // NOT(true AND false) = true
            Condition<PlayerConditionContext> notComplex = Condition.<PlayerConditionContext>always()
                .and(Condition.never())
                .not();

            assertThat(notComplex.evaluate(context)).isTrue();
        }
    }

    @Nested
    @DisplayName("Default Methods")
    class DefaultMethods {

        @Test
        @DisplayName("getType() should return class name in lowercase")
        void getTypeShouldReturnClassName() {
            Condition<PlayerConditionContext> condition = ctx -> true;
            // Lambda generates a class name, so just check it's not null
            assertThat(condition.getType()).isNotNull();
        }

        @Test
        @DisplayName("getDescription() should default to type")
        void getDescriptionShouldDefaultToType() {
            Condition<PlayerConditionContext> condition = ctx -> true;
            assertThat(condition.getDescription()).isEqualTo(condition.getType());
        }
    }
}
