package com.argonathsystems.framework.condition.serialization;

import java.util.Map;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Factory interface for creating conditions from configuration data.
 * 
 * <p>Implementations parse configuration maps and construct the appropriate
 * condition instances.
 * 
 * @param <C> The condition context type
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
@FunctionalInterface
public interface ConditionFactory<C extends ConditionContext> {

    /**
     * Create a condition from configuration data.
     * 
     * @param config The configuration map containing condition parameters
     * @return The constructed condition
     * @throws ConditionParseException if the configuration is invalid
     */
    Condition<C> create(Map<String, Object> config) throws ConditionParseException;
}
