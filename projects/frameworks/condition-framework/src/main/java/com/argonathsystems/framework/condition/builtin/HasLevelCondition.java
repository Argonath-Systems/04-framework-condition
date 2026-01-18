package com.argonathsystems.framework.condition.builtin;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player has reached a minimum level.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasLevelCondition implements Condition<PlayerConditionContext> {

    private final int minLevel;

    /**
     * Create a new level check condition.
     * 
     * @param minLevel The minimum required level
     */
    public HasLevelCondition(int minLevel) {
        if (minLevel < 0) {
            throw new IllegalArgumentException("Minimum level cannot be negative");
        }
        this.minLevel = minLevel;
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.getLevel() >= minLevel;
    }

    @Override
    public String getType() {
        return "has_level";
    }

    @Override
    public String getDescription() {
        return String.format("Level >= %d", minLevel);
    }

    /**
     * Get the required minimum level.
     * 
     * @return The minimum level
     */
    public int getMinLevel() {
        return minLevel;
    }
}
