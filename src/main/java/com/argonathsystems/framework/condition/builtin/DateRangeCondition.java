package com.argonathsystems.framework.condition.builtin;

import java.time.Instant;
import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if the current date is within a specific range.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class DateRangeCondition implements Condition<PlayerConditionContext> {

    private final Instant start;
    private final Instant end;

    /**
     * Create a new date range condition.
     * 
     * @param start Start timestamp (inclusive)
     * @param end End timestamp (inclusive)
     */
    public DateRangeCondition(Instant start, Instant end) {
        this.start = Objects.requireNonNull(start, "Start cannot be null");
        this.end = Objects.requireNonNull(end, "End cannot be null");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        Instant now = context.getTimestamp();
        return !now.isBefore(start) && !now.isAfter(end);
    }
    
    @Override
    public String toString() {
        return "DateRange(" + start + " - " + end + ")";
    }
}
