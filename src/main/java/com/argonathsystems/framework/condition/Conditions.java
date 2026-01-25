package com.argonathsystems.framework.condition;

import com.argonathsystems.framework.condition.builtin.ChanceCondition;
import com.argonathsystems.framework.condition.builtin.HasCurrencyCondition;
import com.argonathsystems.framework.condition.builtin.HasFlagCondition;
import com.argonathsystems.framework.condition.builtin.HasItemCondition;
import com.argonathsystems.framework.condition.builtin.HasLevelCondition;
import com.argonathsystems.framework.condition.builtin.HasPermissionCondition;
import com.argonathsystems.framework.condition.builtin.HasPlaytimeCondition;
import com.argonathsystems.framework.condition.builtin.InBiomeCondition;
import com.argonathsystems.framework.condition.builtin.InWorldCondition;
import com.argonathsystems.framework.condition.builtin.InZoneCondition;
import com.argonathsystems.framework.condition.builtin.NearLocationCondition;

/**
 * Factory class for creating built-in condition instances.
 * 
 * <p>Provides convenient static methods for constructing conditions.
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * Condition<PlayerConditionContext> canEnter = Conditions.hasLevel(20)
 *     .and(Conditions.hasItem("dungeon_key", 1))
 *     .and(Conditions.inZone("dungeon_entrance"));
 * }</pre>
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class Conditions {

    private Conditions() {
        // Utility class - no instantiation
    }

    // ===== Player Conditions =====

    /**
     * Create a condition that checks player level.
     * 
     * @param minLevel The minimum required level
     * @return A new HasLevelCondition
     */
    public static Condition<PlayerConditionContext> hasLevel(int minLevel) {
        return new HasLevelCondition(minLevel);
    }

    /**
     * Create a condition that checks for a permission.
     * 
     * @param permission The required permission node
     * @return A new HasPermissionCondition
     */
    public static Condition<PlayerConditionContext> hasPermission(String permission) {
        return new HasPermissionCondition(permission);
    }

    /**
     * Create a condition that checks playtime.
     * 
     * @param minHours The minimum required hours
     * @return A new HasPlaytimeCondition
     */
    public static Condition<PlayerConditionContext> hasPlaytime(long minHours) {
        return new HasPlaytimeCondition(minHours);
    }

    // ===== Inventory Conditions =====

    /**
     * Create a condition that checks for an item.
     * 
     * @param itemId The item identifier
     * @param count The required count
     * @return A new HasItemCondition
     */
    public static Condition<PlayerConditionContext> hasItem(String itemId, int count) {
        return new HasItemCondition(itemId, count);
    }

    /**
     * Create a condition that checks for an item (at least 1).
     * 
     * @param itemId The item identifier
     * @return A new HasItemCondition
     */
    public static Condition<PlayerConditionContext> hasItem(String itemId) {
        return new HasItemCondition(itemId, 1);
    }

    /**
     * Create a condition that checks for currency.
     * 
     * @param currency The currency type
     * @param amount The required amount
     * @return A new HasCurrencyCondition
     */
    public static Condition<PlayerConditionContext> hasCurrency(String currency, long amount) {
        return new HasCurrencyCondition(currency, amount);
    }

    // ===== Location Conditions =====

    /**
     * Create a condition that checks zone.
     * 
     * @param zoneId The zone identifier
     * @return A new InZoneCondition
     */
    public static Condition<PlayerConditionContext> inZone(String zoneId) {
        return new InZoneCondition(zoneId);
    }

    /**
     * Create a condition that checks biome.
     * 
     * @param biome The biome name
     * @return A new InBiomeCondition
     */
    public static Condition<PlayerConditionContext> inBiome(String biome) {
        return new InBiomeCondition(biome);
    }

    /**
     * Create a condition that checks world.
     * 
     * @param world The world name
     * @return A new InWorldCondition
     */
    public static Condition<PlayerConditionContext> inWorld(String world) {
        return new InWorldCondition(world);
    }

    /**
     * Create a condition that checks proximity to a location.
     * 
     * @param x Target X coordinate
     * @param y Target Y coordinate
     * @param z Target Z coordinate
     * @param radius Maximum distance
     * @return A new NearLocationCondition
     */
    public static Condition<PlayerConditionContext> nearLocation(double x, double y, double z, double radius) {
        return new NearLocationCondition(x, y, z, radius);
    }

    // ===== State Conditions =====

    /**
     * Create a condition that checks for a flag.
     * 
     * @param flagName The flag name
     * @return A new HasFlagCondition
     */
    public static Condition<PlayerConditionContext> hasFlag(String flagName) {
        return new HasFlagCondition(flagName);
    }

    // ===== Random Conditions =====

    /**
     * Create a condition with a random chance.
     * 
     * @param <C> The context type
     * @param probability The probability (0.0 to 1.0)
     * @return A new ChanceCondition
     */
    public static <C extends ConditionContext> Condition<C> chance(double probability) {
        return new ChanceCondition<>(probability);
    }

    /**
     * Create a condition with a random percentage chance.
     * 
     * @param <C> The context type
     * @param percentage The percentage (0 to 100)
     * @return A new ChanceCondition
     */
    public static <C extends ConditionContext> Condition<C> chancePercent(double percentage) {
        return ChanceCondition.fromPercentage(percentage);
    }
}
