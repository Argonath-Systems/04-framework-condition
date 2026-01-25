package com.argonathsystems.framework.condition.builtin;

import java.time.DayOfWeek;
import java.time.ZoneId;
import java.util.Objects;
import java.util.Set;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if the current date corresponds to specific days of the week.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class DayOfWeekCondition implements Condition<PlayerConditionContext> {

    private final Set<DayOfWeek> validDays;
    private final ZoneId zoneId;

    /**
     * Create a new day of week condition.
     * 
     * @param validDays Set of valid days
     * @param zoneId Time zone to use for evaluation
     */
    public DayOfWeekCondition(Set<DayOfWeek> validDays, ZoneId zoneId) {
        this.validDays = Objects.requireNonNull(validDays, "Valid days cannot be null");
        this.zoneId = Objects.requireNonNull(zoneId, "ZoneId cannot be null");
    }

    /**
     * Create a new day of week condition using UTC.
     * 
     * @param validDays Set of valid days
     */
    public DayOfWeekCondition(Set<DayOfWeek> validDays) {
        this(validDays, ZoneId.of("UTC"));
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        DayOfWeek currentDay = context.getTimestamp().atZone(zoneId).getDayOfWeek();
        return validDays.contains(currentDay);
    }
    
    @Override
    public String toString() {
        return "DayOfWeek(" + validDays + ")";
    }
}
