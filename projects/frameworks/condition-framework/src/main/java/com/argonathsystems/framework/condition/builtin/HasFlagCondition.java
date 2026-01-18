package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player has a specific flag set.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasFlagCondition implements Condition<PlayerConditionContext> {

    private final String flagName;

    /**
     * Create a new flag check condition.
     * 
     * @param flagName The flag name to check
     */
    public HasFlagCondition(String flagName) {
        this.flagName = Objects.requireNonNull(flagName, "Flag name cannot be null");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.hasFlag(flagName);
    }

    @Override
    public String getType() {
        return "has_flag";
    }

    @Override
    public String getDescription() {
        return String.format("Has flag: %s", flagName);
    }

    /**
     * Get the flag name.
     * 
     * @return The flag name
     */
    public String getFlagName() {
        return flagName;
    }
}
