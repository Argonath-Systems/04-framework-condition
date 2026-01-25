package com.argonathsystems.framework.condition.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Variadic AND condition that requires ALL conditions to be true.
 * 
 * <p>Evaluates to {@code true} only if all child conditions evaluate to
 * {@code true}. Uses short-circuit evaluation - stops at the first false
 * condition.
 * 
 * <p>If the list of conditions is empty, evaluates to {@code true} (vacuous truth).
 * 
 * @param <C> The context type for evaluation
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class AllCondition<C extends ConditionContext> implements CompositeCondition<C> {

    private final List<Condition<C>> conditions;

    /**
     * Create a new ALL condition.
     * 
     * @param conditions The conditions that must all be true
     * @throws NullPointerException if conditions list is null or contains null elements
     */
    public AllCondition(List<Condition<C>> conditions) {
        Objects.requireNonNull(conditions, "Conditions list cannot be null");
        for (Condition<C> condition : conditions) {
            Objects.requireNonNull(condition, "Condition in list cannot be null");
        }
        this.conditions = List.copyOf(conditions);
    }

    /**
     * Create a new ALL condition from varargs.
     * 
     * @param conditions The conditions that must all be true
     */
    @SafeVarargs
    public AllCondition(Condition<C>... conditions) {
        this(List.of(conditions));
    }

    @Override
    public boolean evaluate(C context) {
        for (Condition<C> condition : conditions) {
            if (!condition.evaluate(context)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public List<Condition<C>> getChildren() {
        return conditions;
    }

    @Override
    public String getType() {
        return "all";
    }

    @Override
    public String getDescription() {
        if (conditions.isEmpty()) {
            return "ALL([empty])";
        }
        List<String> descriptions = new ArrayList<>();
        for (Condition<C> condition : conditions) {
            descriptions.add(condition.getDescription());
        }
        return "ALL(" + String.join(", ", descriptions) + ")";
    }
}
