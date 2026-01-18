package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player has a specific item in their inventory.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasItemCondition implements Condition<PlayerConditionContext> {

    private final String itemId;
    private final int count;

    /**
     * Create a new item check condition.
     * 
     * @param itemId The item identifier
     * @param count The required count (must be at least 1)
     */
    public HasItemCondition(String itemId, int count) {
        this.itemId = Objects.requireNonNull(itemId, "Item ID cannot be null");
        if (count < 1) {
            throw new IllegalArgumentException("Item count must be at least 1");
        }
        this.count = count;
    }

    /**
     * Create a new item check condition requiring at least 1 item.
     * 
     * @param itemId The item identifier
     */
    public HasItemCondition(String itemId) {
        this(itemId, 1);
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.hasItem(itemId, count);
    }

    @Override
    public String getType() {
        return "has_item";
    }

    @Override
    public String getDescription() {
        return String.format("Has item: %s x%d", itemId, count);
    }

    /**
     * Get the required item ID.
     * 
     * @return The item identifier
     */
    public String getItemId() {
        return itemId;
    }

    /**
     * Get the required count.
     * 
     * @return The count
     */
    public int getCount() {
        return count;
    }
}
