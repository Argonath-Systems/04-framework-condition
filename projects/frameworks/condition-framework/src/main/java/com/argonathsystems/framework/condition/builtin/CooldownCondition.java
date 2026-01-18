package com.argonathsystems.framework.condition.builtin;

import java.time.Duration;
import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a specific cooldown is active.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class CooldownCondition implements Condition<PlayerConditionContext> {

    private final String cooldownId;

    /**
     * Create a new cooldown check condition.
     * 
     * @param cooldownId The cooldown ID to check
     */
    public CooldownCondition(String cooldownId) {
        this.cooldownId = Objects.requireNonNull(cooldownId, "Cooldown ID cannot be null");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.isOnCooldown(cooldownId);
    }
    
    @Override
    public String toString() {
        return "Cooldown(" + cooldownId + ")";
    }
}
