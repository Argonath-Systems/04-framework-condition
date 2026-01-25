package com.argonathsystems.framework.condition.builtin;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player is within a radius of a specific location.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class NearLocationCondition implements Condition<PlayerConditionContext> {

    private final double x;
    private final double y;
    private final double z;
    private final double radius;

    /**
     * Create a new near location condition.
     * 
     * @param x Target X coordinate
     * @param y Target Y coordinate
     * @param z Target Z coordinate
     * @param radius Maximum distance (must be positive)
     */
    public NearLocationCondition(double x, double y, double z, double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.x = x;
        this.y = y;
        this.z = z;
        this.radius = radius;
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.isNear(x, y, z, radius);
    }

    @Override
    public String getType() {
        return "near_location";
    }

    @Override
    public String getDescription() {
        return String.format("Within %.1f blocks of (%.1f, %.1f, %.1f)", radius, x, y, z);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public double getRadius() {
        return radius;
    }
}
