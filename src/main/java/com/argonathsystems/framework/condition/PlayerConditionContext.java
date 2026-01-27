package com.argonathsystems.framework.condition;

import com.argonathsystems.framework.accessorapi.data.DataValue;
import java.time.Duration;
import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * Default player-focused context implementation.
 * 
 * <p>Provides a comprehensive context for evaluating player-related conditions.
 * Use the {@link Builder} for flexible context construction.
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * PlayerConditionContext ctx = PlayerConditionContext.builder(playerId)
 *     .withLevel(25)
 *     .withZone("dungeon_entrance")
 *     .withPosition(100, 64, 200)
 *     .withPermission("vip")
 *     .withFlag("completed_tutorial", true)
 *     .withData("customKey", someValue)
 *     .build();
 * }</pre>
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class PlayerConditionContext implements ConditionContext {

    private final UUID playerId;
    private final Instant timestamp;
    private final int level;
    private final String currentZone;
    private final String currentBiome;
    private final String currentWorld;
    private final long worldTime;
    private final double posX;
    private final double posY;
    private final double posZ;
    private final Set<String> permissions;
    private final Set<String> groups;
    private final Map<String, DataValue> flags;
    private final Map<String, Integer> items;
    private final Map<String, Integer> itemTags;
    private final int emptySlots;
    private final Map<String, Duration> cooldowns;
    private final Map<String, Long> currencies;
    private final long playtimeHours;
    private final Map<String, DataValue> additionalData;

    private PlayerConditionContext(Builder builder) {
        this.playerId = builder.playerId;
        this.timestamp = builder.timestamp != null ? builder.timestamp : Instant.now();
        this.level = builder.level;
        this.currentZone = builder.currentZone;
        this.currentBiome = builder.currentBiome;
        this.currentWorld = builder.currentWorld;
        this.worldTime = builder.worldTime;
        this.posX = builder.posX;
        this.posY = builder.posY;
        this.posZ = builder.posZ;
        this.permissions = builder.permissions != null 
            ? Set.copyOf(builder.permissions) 
            : Set.of();
        this.groups = builder.groups != null 
            ? Set.copyOf(builder.groups) 
            : Set.of();
        this.flags = builder.flags != null 
            ? Map.copyOf(builder.flags) 
            : Map.of();
        this.items = builder.items != null 
            ? Map.copyOf(builder.items) 
            : Map.of();
        this.itemTags = builder.itemTags != null 
            ? Map.copyOf(builder.itemTags) 
            : Map.of();
        this.emptySlots = builder.emptySlots;
        this.cooldowns = builder.cooldowns != null 
            ? Map.copyOf(builder.cooldowns) 
            : Map.of();
        this.currencies = builder.currencies != null 
            ? Map.copyOf(builder.currencies) 
            : Map.of();
        this.playtimeHours = builder.playtimeHours;
        this.additionalData = builder.additionalData != null 
            ? Map.copyOf(builder.additionalData) 
            : Map.of();
    }

    @Override
    public UUID getPlayerId() {
        return playerId;
    }

    @Override
    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public Optional<DataValue> getData(String key) {
        return Optional.ofNullable(additionalData.get(key));
    }
    
    @Override
    public Optional<String> getDataString(String key) {
        return getData(key).flatMap(DataValue::asString);
    }
    
    @Override
    public Optional<Integer> getDataInt(String key) {
        return getData(key).flatMap(DataValue::asInt);
    }

    // ===== Player-Specific Accessors =====

    /**
     * Get the player's level.
     * 
     * @return The player level
     */
    public int getLevel() {
        return level;
    }

    /**
     * Get the current zone name.
     * 
     * @return The zone name, or empty string if not in a zone
     */
    public String getCurrentZone() {
        return currentZone != null ? currentZone : "";
    }

    /**
     * Get the current biome name.
     * 
     * @return The biome name, or empty string if unknown
     */
    public String getCurrentBiome() {
        return currentBiome != null ? currentBiome : "";
    }

    /**
     * Get the current world/dimension name.
     * 
     * @return The world name, or empty string if unknown
     */
    public String getCurrentWorld() {
        return currentWorld != null ? currentWorld : "";
    }

    /**
     * Get the current world time (0-24000).
     * 
     * @return World time in ticks
     */
    public long getWorldTime() {
        return worldTime;
    }

    /**
     * Get the player's X position.
     * 
     * @return X coordinate
     */
    public double getPosX() {
        return posX;
    }

    /**
     * Get the player's Y position.
     * 
     * @return Y coordinate
     */
    public double getPosY() {
        return posY;
    }

    /**
     * Get the player's Z position.
     * 
     * @return Z coordinate
     */
    public double getPosZ() {
        return posZ;
    }

    /**
     * Get the player's permissions.
     * 
     * @return Unmodifiable set of permission nodes
     */
    public Set<String> getPermissions() {
        return permissions;
    }

    /**
     * Check if player has a specific permission.
     * 
     * @param permission The permission node to check
     * @return {@code true} if the player has the permission
     */
    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }

    /**
     * Get the player's groups.
     * 
     * @return Unmodifiable set of group names
     */
    public Set<String> getGroups() {
        return groups;
    }

    /**
     * Check if player is in a specific group.
     * 
     * @param group The group name to check
     * @return {@code true} if the player is in the group
     */
    public boolean isInGroup(String group) {
        return groups.contains(group);
    }

    /**
     * Get all player flags.
     * 
     * @return Unmodifiable map of flag name to DataValue
     */
    public Map<String, DataValue> getFlags() {
        return flags;
    }

    /**
     * Get a flag value.
     * 
     * @param flagName The flag name
     * @return Optional containing the flag DataValue if present
     */
    public Optional<DataValue> getFlag(String flagName) {
        return Optional.ofNullable(flags.get(flagName));
    }
    
    /**
     * Get a flag as string.
     */
    public Optional<String> getFlagString(String flagName) {
        return getFlag(flagName).flatMap(DataValue::asString);
    }
    
    /**
     * Get a flag as integer.
     */
    public Optional<Integer> getFlagInt(String flagName) {
        return getFlag(flagName).flatMap(DataValue::asInt);
    }

    /**
     * Check if a boolean flag is set and true.
     * 
     * @param flagName The flag name
     * @return {@code true} if the flag exists and is true
     */
    public boolean hasFlag(String flagName) {
        return getFlag(flagName).flatMap(DataValue::asBool).orElse(false);
    }

    /**
     * Get item count in inventory.
     * 
     * @param itemId The item identifier
     * @return The count of items, or 0 if not present
     */
    public int getItemCount(String itemId) {
        return items.getOrDefault(itemId, 0);
    }

    /**
     * Check if player has at least N of an item.
     * 
     * @param itemId The item identifier
     * @param count The required count
     * @return {@code true} if player has enough
     */
    public boolean hasItem(String itemId, int count) {
        return getItemCount(itemId) >= count;
    }

    /**
     * Get item count by tag.
     * 
     * @param tag The item tag
     * @return The count of items with this tag
     */
    public int getItemTagCount(String tag) {
        return itemTags.getOrDefault(tag, 0);
    }

    /**
     * Check if player has at least N of an item with specific tag.
     * 
     * @param tag The item tag
     * @param count The required count
     * @return {@code true} if player has enough
     */
    public boolean hasItemTag(String tag, int count) {
        return getItemTagCount(tag) >= count;
    }

    /**
     * Get the number of empty inventory slots.
     * 
     * @return Empty slot count
     */
    public int getEmptySlots() {
        return emptySlots;
    }

    /**
     * Check if player has at least N empty slots.
     * 
     * @param count The required count
     * @return {@code true} if player has enough empty slots
     */
    public boolean hasEmptySlots(int count) {
        return emptySlots >= count;
    }

    /**
     * Check if a cooldown is active (remaining time > 0).
     * 
     * @param cooldownId The cooldown ID
     * @return {@code true} if on cooldown
     */
    public boolean isOnCooldown(String cooldownId) {
        Duration remaining = cooldowns.get(cooldownId);
        return remaining != null && !remaining.isNegative() && !remaining.isZero();
    }

    /**
     * Get remaining cooldown duration.
     * 
     * @param cooldownId The cooldown ID
     * @return Duration remaining, or ZERO if not on cooldown
     */
    public Duration getCooldownRemaining(String cooldownId) {
        return cooldowns.getOrDefault(cooldownId, Duration.ZERO);
    }

    /**
     * Get currency amount.
     * 
     * @param currency The currency type
     * @return The amount, or 0 if not present
     */
    public long getCurrency(String currency) {
        return currencies.getOrDefault(currency, 0L);
    }

    /**
     * Check if player has enough currency.
     * 
     * @param currency The currency type
     * @param amount The required amount
     * @return {@code true} if player has enough
     */
    public boolean hasCurrency(String currency, long amount) {
        return getCurrency(currency) >= amount;
    }

    /**
     * Get total playtime in hours.
     * 
     * @return Playtime hours
     */
    public long getPlaytimeHours() {
        return playtimeHours;
    }

    /**
     * Calculate distance to a point.
     * 
     * @param x Target X
     * @param y Target Y
     * @param z Target Z
     * @return The distance
     */
    public double distanceTo(double x, double y, double z) {
        double dx = posX - x;
        double dy = posY - y;
        double dz = posZ - z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    /**
     * Check if within radius of a point.
     * 
     * @param x Target X
     * @param y Target Y
     * @param z Target Z
     * @param radius Maximum distance
     * @return {@code true} if within radius
     */
    public boolean isNear(double x, double y, double z, double radius) {
        return distanceTo(x, y, z) <= radius;
    }

    // ===== Builder =====

    /**
     * Create a new builder for PlayerConditionContext.
     * 
     * @param playerId The player UUID
     * @return A new builder
     */
    public static Builder builder(UUID playerId) {
        return new Builder(playerId);
    }

    /**
     * Builder for constructing PlayerConditionContext instances.
     */
    public static final class Builder {
        private final UUID playerId;
        private Instant timestamp;
        private int level = 1;
        private String currentZone;
        private String currentBiome;
        private String currentWorld;
        private long worldTime;
        private double posX;
        private double posY;
        private double posZ;
        private Set<String> permissions;
        private Set<String> groups;
        private Map<String, DataValue> flags;
        private Map<String, Integer> items;
        private Map<String, Integer> itemTags;
        private int emptySlots;
        private Map<String, Duration> cooldowns;
        private Map<String, Long> currencies;
        private long playtimeHours;
        private Map<String, DataValue> additionalData;

        private Builder(UUID playerId) {
            this.playerId = Objects.requireNonNull(playerId, "Player ID cannot be null");
        }

        public Builder withTimestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public Builder withLevel(int level) {
            this.level = level;
            return this;
        }

        public Builder withZone(String zone) {
            this.currentZone = zone;
            return this;
        }

        public Builder withBiome(String biome) {
            this.currentBiome = biome;
            return this;
        }

        public Builder withWorld(String world) {
            this.currentWorld = world;
            return this;
        }

        public Builder withWorldTime(long worldTime) {
            this.worldTime = worldTime;
            return this;
        }

        public Builder withPosition(double x, double y, double z) {
            this.posX = x;
            this.posY = y;
            this.posZ = z;
            return this;
        }

        public Builder withPermissions(Set<String> permissions) {
            this.permissions = permissions;
            return this;
        }

        public Builder withPermission(String permission) {
            if (this.permissions == null) {
                this.permissions = new java.util.HashSet<>();
            }
            this.permissions.add(permission);
            return this;
        }

        public Builder withGroups(Set<String> groups) {
            this.groups = groups;
            return this;
        }

        public Builder withGroup(String group) {
            if (this.groups == null) {
                this.groups = new java.util.HashSet<>();
            }
            this.groups.add(group);
            return this;
        }

        public Builder withFlags(Map<String, DataValue> flags) {
            this.flags = flags;
            return this;
        }

        public Builder withFlag(String name, DataValue value) {
            if (this.flags == null) {
                this.flags = new HashMap<>();
            }
            this.flags.put(name, value);
            return this;
        }
        
        public Builder withFlagBool(String name, boolean value) {
            return withFlag(name, DataValue.of(value));
        }
        
        public Builder withFlagString(String name, String value) {
            return withFlag(name, DataValue.of(value));
        }
        
        public Builder withFlagInt(String name, int value) {
            return withFlag(name, DataValue.of(value));
        }

        public Builder withItems(Map<String, Integer> items) {
            this.items = items;
            return this;
        }

        public Builder withItem(String itemId, int count) {
            if (this.items == null) {
                this.items = new HashMap<>();
            }
            this.items.put(itemId, count);
            return this;
        }

        public Builder withItemTags(Map<String, Integer> itemTags) {
            this.itemTags = itemTags;
            return this;
        }

        public Builder withItemTag(String tag, int count) {
            if (this.itemTags == null) {
                this.itemTags = new HashMap<>();
            }
            this.itemTags.put(tag, count);
            return this;
        }

        public Builder withEmptySlots(int emptySlots) {
            this.emptySlots = emptySlots;
            return this;
        }

        public Builder withCooldowns(Map<String, Duration> cooldowns) {
            this.cooldowns = cooldowns;
            return this;
        }

        public Builder withCooldown(String id, Duration remaining) {
            if (this.cooldowns == null) {
                this.cooldowns = new HashMap<>();
            }
            this.cooldowns.put(id, remaining);
            return this;
        }

        public Builder withCurrencies(Map<String, Long> currencies) {
            this.currencies = currencies;
            return this;
        }

        public Builder withCurrency(String currency, long amount) {
            if (this.currencies == null) {
                this.currencies = new HashMap<>();
            }
            this.currencies.put(currency, amount);
            return this;
        }

        public Builder withPlaytimeHours(long hours) {
            this.playtimeHours = hours;
            return this;
        }

        public Builder withData(String key, DataValue value) {
            if (this.additionalData == null) {
                this.additionalData = new HashMap<>();
            }
            this.additionalData.put(key, value);
            return this;
        }
        
        public Builder withDataString(String key, String value) {
            return withData(key, DataValue.of(value));
        }
        
        public Builder withDataInt(String key, int value) {
            return withData(key, DataValue.of(value));
        }

        public PlayerConditionContext build() {
            return new PlayerConditionContext(this);
        }
    }
}
