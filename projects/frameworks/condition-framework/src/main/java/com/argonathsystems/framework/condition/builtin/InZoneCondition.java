package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player is in a specific zone.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class InZoneCondition implements Condition<PlayerConditionContext> {

    private final String zoneId;

    /**
     * Create a new zone check condition.
     * 
     * @param zoneId The zone identifier
     */
    public InZoneCondition(String zoneId) {
        this.zoneId = Objects.requireNonNull(zoneId, "Zone ID cannot be null");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return zoneId.equalsIgnoreCase(context.getCurrentZone());
    }

    @Override
    public String getType() {
        return "in_zone";
    }

    @Override
    public String getDescription() {
        return String.format("In zone: %s", zoneId);
    }

    /**
     * Get the required zone ID.
     * 
     * @return The zone identifier
     */
    public String getZoneId() {
        return zoneId;
    }
}
