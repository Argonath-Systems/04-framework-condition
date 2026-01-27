package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.accessorapi.data.DataValue;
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
    private final DataValue expectedValue;

    /**
     * Create a new variable check condition.
     * 
     * @param key The variable key
     * @param expectedValue The expected value
     */
    public HasVariableCondition(String key, DataValue expectedValue) {
        this.key = Objects.requireNonNull(key, "Key cannot be null");
        this.expectedValue = expectedValue;
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.getData(key)
                .map(val -> Objects.equals(val, expectedValue))
                .orElse(expectedValue == null);
    }
    
    @Override
    public String toString() {
        return "HasVariable(" + key + " == " + expectedValue + ")";
    }
}
