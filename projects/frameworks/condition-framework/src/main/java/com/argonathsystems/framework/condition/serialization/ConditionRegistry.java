package com.argonathsystems.framework.condition.serialization;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;

/**
 * Registry for condition factories.
 * 
 * <p>Manages the mapping between condition type identifiers and their factories.
 * 
 * @param <C> The condition context type
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public class ConditionRegistry<C extends ConditionContext> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConditionRegistry.class);

    private final Map<String, ConditionFactory<C>> factories = new HashMap<>();

    public ConditionRegistry() {
        LOGGER.info("Created new ConditionRegistry instance.");
    }

    /**
     * Register a condition factory.
     * 
     * @param type The condition type identifier
     * @param factory The factory for creating conditions of this type
     * @return this registry for method chaining
     */
    public ConditionRegistry<C> register(String type, ConditionFactory<C> factory) {
        Objects.requireNonNull(type, "Type cannot be null");
        Objects.requireNonNull(factory, "Factory cannot be null");
        LOGGER.info("Registering condition factory for type: {}", type);
        factories.put(type.toLowerCase(), factory);
        return this;
    }

    /**
     * Get a factory by type.
     * 
     * @param type The condition type identifier
     * @return Optional containing the factory if found
     */
    public Optional<ConditionFactory<C>> getFactory(String type) {
        ConditionFactory<C> factory = factories.get(type.toLowerCase());
        if (factory != null) {
            LOGGER.debug("Found condition factory for type: {}", type);
        } else {
            LOGGER.warn("Condition factory not found for type: {}", type);
        }
        return Optional.ofNullable(factory);
    }

    /**
     * Check if a condition type is registered.
     * 
     * @param type The condition type identifier
     * @return {@code true} if the type is registered
     */
    public boolean hasFactory(String type) {
        return factories.containsKey(type.toLowerCase());
    }

    /**
     * Get all registered type identifiers.
     * 
     * @return Iterable of type identifiers
     */
    public Iterable<String> getRegisteredTypes() {
        return factories.keySet();
    }

    /**
     * Unregister a condition type.
     * 
     * @param type The condition type identifier
     * @return {@code true} if a factory was removed
     */
    public boolean unregister(String type) {
        return factories.remove(type.toLowerCase()) != null;
    }

    /**
     * Clear all registered factories.
     */
    public void clear() {
        factories.clear();
    }
}
