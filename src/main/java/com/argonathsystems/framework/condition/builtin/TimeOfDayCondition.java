package com.argonathsystems.framework.condition.builtin;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;
import com.argonathsystems.framework.core.validation.Validators;

/**
 * Condition that checks if the current world time is within a specific range.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class TimeOfDayCondition implements Condition<PlayerConditionContext> {

    private final long minTime;
    private final long maxTime;

    /**
     * Create a new time of day condition.
     * 
     * @param minTime Minimum world time (inclusive)
     * @param maxTime Maximum world time (inclusive)
     */
    public TimeOfDayCondition(long minTime, long maxTime) {
        this.minTime = minTime;
        this.maxTime = maxTime;
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        long time = context.getWorldTime();
        return time >= minTime && time <= maxTime;
    }
    
    @Override
    public String toString() {
        return "TimeOfDay(" + minTime + "-" + maxTime + ")";
    }
}
