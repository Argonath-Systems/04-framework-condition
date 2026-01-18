package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a context variable matches an expected value.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasVariableCondition implements Condition<PlayerConditionContext> {

    private final String key;
    private final Object expectedValue;

    /**
     * Create a new variable check condition.
     * 
     * @param key The variable key
     * @param expectedValue The expected value (uses equals())
     */
    public HasVariableCondition(String key, Object expectedValue) {
        this.key = Objects.requireNonNull(key, "Key cannot be null");
        this.expectedValue = expectedValue;
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.getData(key, Object.class)
                .map(val -> Objects.equals(val, expectedValue))
                .orElse(expectedValue == null);
    }
    
    @Override
    public String toString() {
        return "HasVariable(" + key + " == " + expectedValue + ")";
    }
}
