package com.argonathsystems.framework.condition.builtin;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;
import com.argonathsystems.framework.core.validation.Validators;

/**
 * Condition that checks if a player has enough empty inventory slots.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasEmptySlotsCondition implements Condition<PlayerConditionContext> {

    private final int count;

    /**
     * Create a new empty slots check condition.
     * 
     * @param count The required empty slot count (must be positive)
     */
    public HasEmptySlotsCondition(int count) {
        this.count = Validators.requirePositive(count, "Count");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.hasEmptySlots(count);
    }
    
    @Override
    public String toString() {
        return "HasEmptySlots(" + count + ")";
    }
}
