package com.argonathsystems.framework.condition.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Variadic OR condition that requires ANY condition to be true.
 * 
 * <p>Evaluates to {@code true} if at least one child condition evaluates to
 * {@code true}. Uses short-circuit evaluation - stops at the first true
 * condition.
 * 
 * <p>If the list of conditions is empty, evaluates to {@code false}.
 * 
 * @param <C> The context type for evaluation
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class AnyCondition<C extends ConditionContext> implements CompositeCondition<C> {

    private final List<Condition<C>> conditions;

    /**
     * Create a new ANY condition.
     * 
     * @param conditions The conditions where at least one must be true
     * @throws NullPointerException if conditions list is null or contains null elements
     */
    public AnyCondition(List<Condition<C>> conditions) {
        Objects.requireNonNull(conditions, "Conditions list cannot be null");
        for (Condition<C> condition : conditions) {
            Objects.requireNonNull(condition, "Condition in list cannot be null");
        }
        this.conditions = List.copyOf(conditions);
    }

    /**
     * Create a new ANY condition from varargs.
     * 
     * @param conditions The conditions where at least one must be true
     */
    @SafeVarargs
    public AnyCondition(Condition<C>... conditions) {
        this(List.of(conditions));
    }

    @Override
    public boolean evaluate(C context) {
        for (Condition<C> condition : conditions) {
            if (condition.evaluate(context)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Condition<C>> getChildren() {
        return conditions;
    }

    @Override
    public String getType() {
        return "any";
    }

    @Override
    public String getDescription() {
        if (conditions.isEmpty()) {
            return "ANY([empty])";
        }
        List<String> descriptions = new ArrayList<>();
        for (Condition<C> condition : conditions) {
            descriptions.add(condition.getDescription());
        }
        return "ANY(" + String.join(", ", descriptions) + ")";
    }
}
