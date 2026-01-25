package com.argonathsystems.framework.condition.builtin;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player has a minimum playtime.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasPlaytimeCondition implements Condition<PlayerConditionContext> {

    private final long minHours;

    /**
     * Create a new playtime check condition.
     * 
     * @param minHours The minimum required hours of playtime
     */
    public HasPlaytimeCondition(long minHours) {
        if (minHours < 0) {
            throw new IllegalArgumentException("Minimum hours cannot be negative");
        }
        this.minHours = minHours;
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.getPlaytimeHours() >= minHours;
    }

    @Override
    public String getType() {
        return "has_playtime";
    }

    @Override
    public String getDescription() {
        return String.format("Playtime >= %d hours", minHours);
    }

    /**
     * Get the required minimum playtime.
     * 
     * @return The minimum hours
     */
    public long getMinHours() {
        return minHours;
    }
}
