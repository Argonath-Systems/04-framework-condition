package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player is in a specific group.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class IsInGroupCondition implements Condition<PlayerConditionContext> {

    private final String group;

    /**
     * Create a new group check condition.
     * 
     * @param group The required group name
     */
    public IsInGroupCondition(String group) {
        this.group = Objects.requireNonNull(group, "Group cannot be null");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.isInGroup(group);
    }
    
    @Override
    public String toString() {
        return "IsInGroup(" + group + ")";
    }
}
