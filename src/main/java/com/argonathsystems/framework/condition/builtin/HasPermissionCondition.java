package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player has a specific permission.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasPermissionCondition implements Condition<PlayerConditionContext> {

    private final String permission;

    /**
     * Create a new permission check condition.
     * 
     * @param permission The required permission node
     */
    public HasPermissionCondition(String permission) {
        this.permission = Objects.requireNonNull(permission, "Permission cannot be null");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.hasPermission(permission);
    }

    @Override
    public String getType() {
        return "has_permission";
    }

    @Override
    public String getDescription() {
        return String.format("Has permission: %s", permission);
    }

    /**
     * Get the required permission.
     * 
     * @return The permission node
     */
    public String getPermission() {
        return permission;
    }
}
