package com.argonathsystems.framework.condition;

import java.util.List;

import com.argonathsystems.framework.condition.composite.AllCondition;
import com.argonathsystems.framework.condition.composite.AndCondition;
import com.argonathsystems.framework.condition.composite.AnyCondition;
import com.argonathsystems.framework.condition.composite.NotCondition;
import com.argonathsystems.framework.condition.composite.OrCondition;

/**
 * Base condition interface with composition support.
 * 
 * <p>Conditions are the fundamental building blocks for creating complex
 * conditional logic. Each condition evaluates against a context and returns
 * a boolean result.
 * 
 * <h2>Composition</h2>
 * <p>Conditions can be composed using fluent methods:
 * <pre>{@code
 * Condition<C> combined = condition1
 *     .and(condition2)
 *     .or(condition3)
 *     .not();
 * }</pre>
 * 
 * <h2>Static Factories</h2>
 * <p>Utility conditions are available via static factories:
 * <pre>{@code
 * Condition<C> alwaysTrue = Condition.always();
 * Condition<C> alwaysFalse = Condition.never();
 * Condition<C> allMet = Condition.all(List.of(c1, c2, c3));
 * Condition<C> anyMet = Condition.any(List.of(c1, c2, c3));
 * }</pre>
 * 
 * @param <C> The context type for evaluation, must extend {@link ConditionContext}
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
@FunctionalInterface
public interface Condition<C extends ConditionContext> {

    /**
     * Evaluate this condition against a context.
     * 
     * @param context The evaluation context containing all necessary data
     * @return {@code true} if the condition is met, {@code false} otherwise
     */
    boolean evaluate(C context);

    /**
     * Get a human-readable description of this condition.
     * 
     * <p>Default implementation returns the condition type.
     * Override to provide more descriptive messages.
     * 
     * @return Human-readable description
     */
    default String getDescription() {
        return getType();
    }

    /**
     * Get the unique condition type identifier for serialization.
     * 
     * <p>This identifier is used when serializing/deserializing conditions
     * to/from configuration files.
     * 
     * @return Unique type identifier (e.g., "has_level", "in_zone")
     */
    default String getType() {
        return getClass().getSimpleName().toLowerCase();
    }

    // ===== Composition Methods =====

    /**
     * Create a new condition that requires both this and another condition to be true.
     * 
     * @param other The other condition to AND with
     * @return A new condition representing (this AND other)
     */
    default Condition<C> and(Condition<C> other) {
        return new AndCondition<>(this, other);
    }

    /**
     * Create a new condition that requires either this or another condition to be true.
     * 
     * @param other The other condition to OR with
     * @return A new condition representing (this OR other)
     */
    default Condition<C> or(Condition<C> other) {
        return new OrCondition<>(this, other);
    }

    /**
     * Create a new condition that negates this condition.
     * 
     * @return A new condition representing NOT(this)
     */
    default Condition<C> not() {
        return new NotCondition<>(this);
    }

    // ===== Static Factories =====

    /**
     * Create a condition that always evaluates to true.
     * 
     * @param <C> The context type
     * @return A condition that always returns true
     */
    static <C extends ConditionContext> Condition<C> always() {
        return new AlwaysCondition<>();
    }

    /**
     * Create a condition that always evaluates to false.
     * 
     * @param <C> The context type
     * @return A condition that always returns false
     */
    static <C extends ConditionContext> Condition<C> never() {
        return new NeverCondition<>();
    }

    /**
     * Create a condition that requires ALL of the given conditions to be true.
     * 
     * <p>This is equivalent to chaining multiple {@link #and(Condition)} calls
     * but allows for dynamic condition lists.
     * 
     * @param <C> The context type
     * @param conditions The conditions that must all be true
     * @return A new condition representing (c1 AND c2 AND c3 AND ...)
     */
    static <C extends ConditionContext> Condition<C> all(List<Condition<C>> conditions) {
        return new AllCondition<>(conditions);
    }

    /**
     * Create a condition that requires ANY of the given conditions to be true.
     * 
     * <p>This is equivalent to chaining multiple {@link #or(Condition)} calls
     * but allows for dynamic condition lists.
     * 
     * @param <C> The context type
     * @param conditions The conditions where at least one must be true
     * @return A new condition representing (c1 OR c2 OR c3 OR ...)
     */
    static <C extends ConditionContext> Condition<C> any(List<Condition<C>> conditions) {
        return new AnyCondition<>(conditions);
    }
}

/**
 * A condition that always evaluates to true.
 */
final class AlwaysCondition<C extends ConditionContext> implements Condition<C> {
    
    @Override
    public boolean evaluate(C context) {
        return true;
    }

    @Override
    public String getType() {
        return "always";
    }

    @Override
    public String getDescription() {
        return "Always true";
    }
}

/**
 * A condition that always evaluates to false.
 */
final class NeverCondition<C extends ConditionContext> implements Condition<C> {
    
    @Override
    public boolean evaluate(C context) {
        return false;
    }

    @Override
    public String getType() {
        return "never";
    }

    @Override
    public String getDescription() {
        return "Always false";
    }
}
