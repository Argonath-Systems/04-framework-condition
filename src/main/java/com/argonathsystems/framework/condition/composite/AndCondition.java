package com.argonathsystems.framework.condition.composite;

import java.util.List;
import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Logical AND composition of two conditions.
 * 
 * <p>Evaluates to {@code true} only if both left and right conditions
 * evaluate to {@code true}. Uses short-circuit evaluation - if the left
 * condition is false, the right condition is not evaluated.
 * 
 * @param <C> The context type for evaluation
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class AndCondition<C extends ConditionContext> implements CompositeCondition<C> {

    private final Condition<C> left;
    private final Condition<C> right;

    /**
     * Create a new AND condition.
     * 
     * @param left The left condition
     * @param right The right condition
     * @throws NullPointerException if either condition is null
     */
    public AndCondition(Condition<C> left, Condition<C> right) {
        this.left = Objects.requireNonNull(left, "Left condition cannot be null");
        this.right = Objects.requireNonNull(right, "Right condition cannot be null");
    }

    @Override
    public boolean evaluate(C context) {
        return left.evaluate(context) && right.evaluate(context);
    }

    @Override
    public List<Condition<C>> getChildren() {
        return List.of(left, right);
    }

    @Override
    public String getType() {
        return "and";
    }

    @Override
    public String getDescription() {
        return String.format("(%s AND %s)", left.getDescription(), right.getDescription());
    }

    /**
     * Get the left condition.
     * 
     * @return The left condition
     */
    public Condition<C> getLeft() {
        return left;
    }

    /**
     * Get the right condition.
     * 
     * @return The right condition
     */
    public Condition<C> getRight() {
        return right;
    }
}
