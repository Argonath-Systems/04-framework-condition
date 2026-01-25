package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player is in a specific world/dimension.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class InWorldCondition implements Condition<PlayerConditionContext> {

    private final String world;

    /**
     * Create a new world check condition.
     * 
     * @param world The world name
     */
    public InWorldCondition(String world) {
        this.world = Objects.requireNonNull(world, "World cannot be null");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return world.equalsIgnoreCase(context.getCurrentWorld());
    }

    @Override
    public String getType() {
        return "in_world";
    }

    @Override
    public String getDescription() {
        return String.format("In world: %s", world);
    }

    /**
     * Get the required world.
     * 
     * @return The world name
     */
    public String getWorld() {
        return world;
    }
}
