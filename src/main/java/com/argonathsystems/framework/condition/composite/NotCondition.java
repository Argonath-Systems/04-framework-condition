package com.argonathsystems.framework.condition.composite;

import java.util.List;
import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Logical NOT negation of a condition.
 * 
 * <p>Evaluates to {@code true} if the inner condition evaluates to {@code false},
 * and vice versa.
 * 
 * @param <C> The context type for evaluation
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class NotCondition<C extends ConditionContext> implements CompositeCondition<C> {

    private final Condition<C> inner;

    /**
     * Create a new NOT condition.
     * 
     * @param inner The condition to negate
     * @throws NullPointerException if inner condition is null
     */
    public NotCondition(Condition<C> inner) {
        this.inner = Objects.requireNonNull(inner, "Inner condition cannot be null");
    }

    @Override
    public boolean evaluate(C context) {
        return !inner.evaluate(context);
    }

    @Override
    public List<Condition<C>> getChildren() {
        return List.of(inner);
    }

    @Override
    public String getType() {
        return "not";
    }

    @Override
    public String getDescription() {
        return String.format("NOT(%s)", inner.getDescription());
    }

    /**
     * Get the inner condition being negated.
     * 
     * @return The inner condition
     */
    public Condition<C> getInner() {
        return inner;
    }
}
