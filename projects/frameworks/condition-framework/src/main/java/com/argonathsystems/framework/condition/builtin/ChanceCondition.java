package com.argonathsystems.framework.condition.builtin;

import java.util.concurrent.ThreadLocalRandom;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Condition that evaluates to true with a random probability.
 * 
 * <p>This condition uses a random number generator to determine if it
 * should pass. Note that this condition may produce different results
 * on each evaluation.
 * 
 * @param <C> The context type
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class ChanceCondition<C extends ConditionContext> implements Condition<C> {

    private final double probability;

    /**
     * Create a new chance condition.
     * 
     * @param probability The probability of success (0.0 to 1.0)
     */
    public ChanceCondition(double probability) {
        if (probability < 0.0 || probability > 1.0) {
            throw new IllegalArgumentException("Probability must be between 0.0 and 1.0");
        }
        this.probability = probability;
    }

    /**
     * Create a new chance condition from a percentage.
     * 
     * @param <C> The context type
     * @param percentage The percentage chance (0 to 100)
     * @return A new ChanceCondition
     */
    public static <C extends ConditionContext> ChanceCondition<C> fromPercentage(double percentage) {
        return new ChanceCondition<>(percentage / 100.0);
    }

    @Override
    public boolean evaluate(C context) {
        return ThreadLocalRandom.current().nextDouble() < probability;
    }

    @Override
    public String getType() {
        return "chance";
    }

    @Override
    public String getDescription() {
        return String.format("%.1f%% chance", probability * 100);
    }

    /**
     * Get the probability.
     * 
     * @return The probability (0.0 to 1.0)
     */
    public double getProbability() {
        return probability;
    }
}
