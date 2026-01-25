package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;
import com.argonathsystems.framework.core.validation.Validators;

/**
 * Condition that checks if a player has items with a specific tag.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasItemTagCondition implements Condition<PlayerConditionContext> {

    private final String tag;
    private final int count;

    /**
     * Create a new item tag check condition.
     * 
     * @param tag The required item tag
     * @param count The required count (must be positive)
     */
    public HasItemTagCondition(String tag, int count) {
        this.tag = Objects.requireNonNull(tag, "Tag cannot be null");
        this.count = Validators.requirePositive(count, "Count");
    }

    /**
     * Create a new item tag check condition for a single item.
     *
     * @param tag The required item tag
     */
    public HasItemTagCondition(String tag) {
        this(tag, 1);
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.hasItemTag(tag, count);
    }
    
    @Override
    public String toString() {
        return "HasItemTag(" + tag + ", " + count + ")";
    }
}
