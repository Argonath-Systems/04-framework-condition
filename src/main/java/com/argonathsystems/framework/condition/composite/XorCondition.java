package com.argonathsystems.framework.condition.composite;

import java.util.List;
import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Logical XOR (exclusive or) composition of conditions.
 * 
 * <p>Evaluates to {@code true} if exactly one of the child conditions
 * evaluates to {@code true}. All children are always evaluated.
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * // Player must have exactly ONE of these badges
 * Condition<C> xor = new XorCondition<>(List.of(
 *     hasFlag("badge_warrior"),
 *     hasFlag("badge_mage"),
 *     hasFlag("badge_rogue")
 * ));
 * }</pre>
 * 
 * @param <C> The context type for evaluation
 * @author argonathsystems Team
 * @version 2.1.0
 * @since 2.1.0
 */
public final class XorCondition<C extends ConditionContext> implements CompositeCondition<C> {

    private final List<Condition<C>> conditions;

    /**
     * Create a new XOR condition from a list of conditions.
     * 
     * @param conditions The conditions to XOR together
     * @throws NullPointerException if conditions is null
     * @throws IllegalArgumentException if conditions list is empty
     */
    public XorCondition(List<Condition<C>> conditions) {
        Objects.requireNonNull(conditions, "Conditions cannot be null");
        if (conditions.isEmpty()) {
            throw new IllegalArgumentException("XOR condition requires at least one child condition");
        }
        this.conditions = List.copyOf(conditions);
    }

    /**
     * Create a new XOR condition from two conditions.
     * 
     * @param left The left condition
     * @param right The right condition
     * @throws NullPointerException if either condition is null
     */
    public XorCondition(Condition<C> left, Condition<C> right) {
        this(List.of(
            Objects.requireNonNull(left, "Left condition cannot be null"),
            Objects.requireNonNull(right, "Right condition cannot be null")
        ));
    }

    @Override
    public boolean evaluate(C context) {
        int trueCount = 0;
        for (Condition<C> condition : conditions) {
            if (condition.evaluate(context)) {
                trueCount++;
                // Short-circuit: if more than one is true, XOR is false
                if (trueCount > 1) {
                    return false;
                }
            }
        }
        return trueCount == 1;
    }

    @Override
    public List<Condition<C>> getChildren() {
        return conditions;
    }

    @Override
    public String getType() {
        return "xor";
    }

    @Override
    public String getDescription() {
        if (conditions.size() == 2) {
            return String.format("(%s XOR %s)", 
                conditions.get(0).getDescription(), 
                conditions.get(1).getDescription());
        }
        return "Exactly one of: " + conditions.stream()
            .map(Condition::getDescription)
            .toList();
    }
}
