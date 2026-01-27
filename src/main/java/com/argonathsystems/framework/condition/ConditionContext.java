package com.argonathsystems.framework.condition;

import com.argonathsystems.framework.accessorapi.data.DataValue;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

/**
 * Base context interface for condition evaluation.
 * 
 * <p>A condition context provides all the data needed to evaluate conditions.
 * This interface defines the minimal contract that all contexts must satisfy.
 * Extend this interface to add domain-specific data accessors.
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * public class QuestConditionContext implements ConditionContext {
 *     private final UUID playerId;
 *     private final QuestProgress progress;
 *     
 *     // ... implement required methods
 *     
 *     public QuestProgress getQuestProgress() {
 *         return progress;
 *     }
 * }
 * }</pre>
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 * @see PlayerConditionContext
 */
public interface ConditionContext {

    /**
     * Get the player UUID being evaluated.
     * 
     * <p>Most conditions are player-centric, so this is the primary identifier.
     * For non-player conditions, this may return {@code null}.
     * 
     * @return The player UUID, or {@code null} if not player-specific
     */
    UUID getPlayerId();

    /**
     * Get the current timestamp of evaluation.
     * 
     * <p>Used by time-based conditions to determine current time.
     * This allows for testing with controlled time values.
     * 
     * @return The current timestamp
     */
    Instant getTimestamp();

    /**
     * Get arbitrary data by key.
     * 
     * <p>Provides a flexible mechanism for storing and retrieving
     * additional context data without changing the interface.
     * 
     * @param key The data key
     * @return Optional containing the DataValue if present
     */
    Optional<DataValue> getData(String key);

    /**
     * Get data as string.
     * 
     * @param key The data key
     * @return Optional containing the string value if present
     */
    default Optional<String> getDataString(String key) {
        return getData(key).flatMap(DataValue::asString);
    }

    /**
     * Get data as integer.
     * 
     * @param key The data key
     * @return Optional containing the integer value if present
     */
    default Optional<Integer> getDataInt(String key) {
        return getData(key).flatMap(DataValue::asInt);
    }

    /**
     * Check if the context has data for the given key.
     * 
     * @param key The data key to check
     * @return {@code true} if data exists for the key
     */
    default boolean hasData(String key) {
        return getData(key).isPresent();
    }
}
