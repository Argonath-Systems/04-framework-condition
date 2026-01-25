package com.argonathsystems.framework.condition.composite;

import java.util.List;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Base interface for conditions that contain other conditions.
 * 
 * <p>Composite conditions combine multiple child conditions using
 * logical operators. This interface provides access to the children
 * for debugging, serialization, and evaluation tracing.
 * 
 * @param <C> The context type for evaluation
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public interface CompositeCondition<C extends ConditionContext> extends Condition<C> {

    /**
     * Get the child conditions contained in this composite.
     * 
     * @return Unmodifiable list of child conditions
     */
    List<Condition<C>> getChildren();

    /**
     * Check if this composite contains any children.
     * 
     * @return {@code true} if there are child conditions
     */
    default boolean hasChildren() {
        return !getChildren().isEmpty();
    }

    /**
     * Get the number of child conditions.
     * 
     * @return The count of children
     */
    default int getChildCount() {
        return getChildren().size();
    }
}
