package com.argonathsystems.framework.condition.serialization;

import java.time.DayOfWeek;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.argonathsystems.framework.accessorapi.data.DataValue;
import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;
import com.argonathsystems.framework.condition.PlayerConditionContext;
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
import com.argonathsystems.framework.condition.builtin.IsInGroupCondition;
import com.argonathsystems.framework.condition.builtin.HasItemTagCondition;
import com.argonathsystems.framework.condition.builtin.HasEmptySlotsCondition;
import com.argonathsystems.framework.condition.builtin.TimeOfDayCondition;
import com.argonathsystems.framework.condition.builtin.HasVariableCondition;
import com.argonathsystems.framework.condition.builtin.CooldownCondition;
import com.argonathsystems.framework.condition.builtin.DateRangeCondition;
import com.argonathsystems.framework.condition.builtin.DayOfWeekCondition;
import com.argonathsystems.framework.condition.composite.AllCondition;
import com.argonathsystems.framework.condition.composite.AnyCondition;
import com.argonathsystems.framework.condition.composite.NotCondition;
import com.argonathsystems.framework.condition.composite.XorCondition;

/**
 * Serializer for conditions to/from configuration maps.
 * 
 * <p>Provides serialization and deserialization of conditions from
 * Map-based configurations (suitable for YAML, JSON, etc.).
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * ConditionSerializer<PlayerConditionContext> serializer = 
 *     ConditionSerializer.forPlayerContext();
 * serializer.registerDefaults();
 * 
 * Map<String, Object> config = loadFromYaml();
 * Condition<PlayerConditionContext> condition = serializer.deserialize(config);
 * }</pre>
 * 
 * @param <C> The condition context type
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public class ConditionSerializer<C extends ConditionContext> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConditionSerializer.class);

    private final ConditionRegistry<C> registry;

    /**
     * Create a new condition serializer with an empty registry.
     */
    public ConditionSerializer() {
        this.registry = new ConditionRegistry<>();
    }

    /**
     * Create a new condition serializer with an existing registry.
     * 
     * @param registry The registry to use
     */
    public ConditionSerializer(ConditionRegistry<C> registry) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
    }

    /**
     * Create a serializer configured for PlayerConditionContext.
     * 
     * @return A new serializer with PlayerConditionContext
     */
    public static ConditionSerializer<PlayerConditionContext> forPlayerContext() {
        ConditionSerializer<PlayerConditionContext> serializer = new ConditionSerializer<>();
        serializer.registerDefaults();
        return serializer;
    }

    /**
     * Get the underlying registry.
     * 
     * @return The condition registry
     */
    public ConditionRegistry<C> getRegistry() {
        return registry;
    }

    /**
     * Register a custom condition type.
     * 
     * @param type The condition type identifier
     * @param factory The factory for creating conditions
     * @return this serializer for method chaining
     */
    public ConditionSerializer<C> register(String type, ConditionFactory<C> factory) {
        registry.register(type, factory);
        return this;
    }

    /**
     * Register all default condition types for PlayerConditionContext.
     * 
     * <p>This method should only be called on serializers for PlayerConditionContext.
     * 
     * @return this serializer for method chaining
     */
    @SuppressWarnings("unchecked")
    public ConditionSerializer<C> registerDefaults() {
        LOGGER.info("Registering default conditions for PlayerConditionContext");
        // Player conditions
        registry.register("has_level", config -> {
            int minLevel = getRequiredInt(config, "min_level");
            return (Condition<C>) new HasLevelCondition(minLevel);
        });

        registry.register("has_permission", config -> {
            String permission = getRequiredString(config, "permission");
            return (Condition<C>) new HasPermissionCondition(permission);
        });

        registry.register("has_playtime", config -> {
            long minHours = getRequiredLong(config, "min_hours");
            return (Condition<C>) new HasPlaytimeCondition(minHours);
        });

        registry.register("is_in_group", config -> {
            String group = getRequiredString(config, "group");
            return (Condition<C>) new IsInGroupCondition(group);
        });

        // Inventory conditions
        registry.register("has_item", config -> {
            String itemId = getRequiredString(config, "item_id");
            int count = getOptionalInt(config, "count", 1);
            return (Condition<C>) new HasItemCondition(itemId, count);
        });

        registry.register("has_currency", config -> {
            String currency = getRequiredString(config, "currency");
            long amount = getRequiredLong(config, "amount");
            return (Condition<C>) new HasCurrencyCondition(currency, amount);
        });

        registry.register("has_item_tag", config -> {
            String tag = getRequiredString(config, "tag");
            int count = getOptionalInt(config, "count", 1);
            return (Condition<C>) new HasItemTagCondition(tag, count);
        });

        registry.register("has_empty_slots", config -> {
            int count = getRequiredInt(config, "count");
            return (Condition<C>) new HasEmptySlotsCondition(count);
        });

        // Location conditions
        registry.register("in_zone", config -> {
            String zoneId = getRequiredString(config, "zone_id");
            return (Condition<C>) new InZoneCondition(zoneId);
        });

        registry.register("in_biome", config -> {
            String biome = getRequiredString(config, "biome");
            return (Condition<C>) new InBiomeCondition(biome);
        });

        registry.register("in_world", config -> {
            String world = getRequiredString(config, "world");
            return (Condition<C>) new InWorldCondition(world);
        });

        registry.register("near_location", config -> {
            double x = getRequiredDouble(config, "x");
            double y = getRequiredDouble(config, "y");
            double z = getRequiredDouble(config, "z");
            double radius = getRequiredDouble(config, "radius");
            return (Condition<C>) new NearLocationCondition(x, y, z, radius);
        });

        // Time conditions
        registry.register("in_time_range", config -> {
            long min = getRequiredLong(config, "min");
            long max = getRequiredLong(config, "max");
            return (Condition<C>) new TimeOfDayCondition(min, max);
        });

        registry.register("date_range", config -> {
            String start = getRequiredString(config, "start");
            String end = getRequiredString(config, "end");
            return (Condition<C>) new DateRangeCondition(
                Instant.parse(start), 
                Instant.parse(end));
        });

        registry.register("day_of_week", config -> {
            List<String> days = getRequiredStringList(config, "days");
            Set<DayOfWeek> daySet = days.stream()
                .map(d -> DayOfWeek.valueOf(d.toUpperCase()))
                .collect(Collectors.toSet());
            return (Condition<C>) new DayOfWeekCondition(daySet);
        });

        // State conditions
        registry.register("has_flag", config -> {
            String flag = getRequiredString(config, "flag");
            return (Condition<C>) new HasFlagCondition(flag);
        });

        registry.register("has_variable", config -> {
            String key = getRequiredString(config, "key");
            Object value = config.get("value");
            DataValue dataValue = convertObjectToDataValue(value);
            return (Condition<C>) new HasVariableCondition(key, dataValue);
        });

        registry.register("is_on_cooldown", config -> {
            String id = getRequiredString(config, "id");
            return (Condition<C>) new CooldownCondition(id);
        });

        // Random conditions
        registry.register("chance", config -> {
            double probability = getRequiredDouble(config, "probability");
            return (Condition<C>) new ChanceCondition<C>(probability);
        });

        // Composite conditions
        registry.register("all", config -> {
            List<Map<String, Object>> conditions = getRequiredList(config, "conditions");
            List<Condition<C>> parsed = new ArrayList<>();
            for (Map<String, Object> condConfig : conditions) {
                parsed.add(deserialize(condConfig));
            }
            return new AllCondition<>(parsed);
        });

        registry.register("any", config -> {
            List<Map<String, Object>> conditions = getRequiredList(config, "conditions");
            List<Condition<C>> parsed = new ArrayList<>();
            for (Map<String, Object> condConfig : conditions) {
                parsed.add(deserialize(condConfig));
            }
            return new AnyCondition<>(parsed);
        });

        registry.register("xor", config -> {
            List<Map<String, Object>> conditions = getRequiredList(config, "conditions");
            List<Condition<C>> parsed = new ArrayList<>();
            for (Map<String, Object> condConfig : conditions) {
                parsed.add(deserialize(condConfig));
            }
            return new XorCondition<>(parsed);
        });

        registry.register("not", config -> {
            Map<String, Object> innerConfig = getRequiredMap(config, "condition");
            Condition<C> inner = deserialize(innerConfig);
            return new NotCondition<>(inner);
        });

        // Utility conditions
        registry.register("always", config -> ctx -> true);
        registry.register("never", config -> ctx -> false);

        return this;
    }

    /**
     * Deserialize a condition from a configuration map.
     * 
     * @param config The configuration map
     * @return The deserialized condition
     * @throws ConditionParseException if deserialization fails
     */
    public Condition<C> deserialize(Map<String, Object> config) throws ConditionParseException {
        String type = getRequiredString(config, "type");
        LOGGER.trace("Deserializing condition of type: {}", type);
        
        ConditionFactory<C> factory = registry.getFactory(type)
            .orElseThrow(() -> {
                LOGGER.error("Unknown condition type: {}", type);
                return ConditionParseException.unknownType(type);
            });
        
        try {
            return factory.create(config);
        } catch (Exception e) {
            LOGGER.error("Failed to create condition of type: {}", type, e);
            throw e;
        }
    }

    // ===== Helper Methods =====

    private String getRequiredString(Map<String, Object> config, String key) {
        Object value = config.get(key);
        if (value == null) {
            throw ConditionParseException.missingField(key);
        }
        if (!(value instanceof String)) {
            throw ConditionParseException.invalidType(key, "String", value.getClass().getSimpleName());
        }
        return (String) value;
    }

    private int getRequiredInt(Map<String, Object> config, String key) {
        Object value = config.get(key);
        if (value == null) {
            throw ConditionParseException.missingField(key);
        }
        if (value instanceof Number n) {
            return n.intValue();
        }
        throw ConditionParseException.invalidType(key, "Integer", value.getClass().getSimpleName());
    }

    private int getOptionalInt(Map<String, Object> config, String key, int defaultValue) {
        Object value = config.get(key);
        if (value == null) {
            return defaultValue;
        }
        if (value instanceof Number n) {
            return n.intValue();
        }
        throw ConditionParseException.invalidType(key, "Integer", value.getClass().getSimpleName());
    }

    private long getRequiredLong(Map<String, Object> config, String key) {
        Object value = config.get(key);
        if (value == null) {
            throw ConditionParseException.missingField(key);
        }
        if (value instanceof Number n) {
            return n.longValue();
        }
        throw ConditionParseException.invalidType(key, "Long", value.getClass().getSimpleName());
    }

    private double getRequiredDouble(Map<String, Object> config, String key) {
        Object value = config.get(key);
        if (value == null) {
            throw ConditionParseException.missingField(key);
        }
        if (value instanceof Number n) {
            return n.doubleValue();
        }
        throw ConditionParseException.invalidType(key, "Double", value.getClass().getSimpleName());
    }

    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> getRequiredList(Map<String, Object> config, String key) {
        Object value = config.get(key);
        if (value == null) {
            throw ConditionParseException.missingField(key);
        }
        if (!(value instanceof List)) {
            throw ConditionParseException.invalidType(key, "List", value.getClass().getSimpleName());
        }
        return (List<Map<String, Object>>) value;
    }

    @SuppressWarnings("unchecked")
    private List<String> getRequiredStringList(Map<String, Object> config, String key) {
        Object value = config.get(key);
        if (value == null) {
            throw ConditionParseException.missingField(key);
        }
        if (!(value instanceof List)) {
            throw ConditionParseException.invalidType(key, "List", value.getClass().getSimpleName());
        }
        return (List<String>) value;
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> getRequiredMap(Map<String, Object> config, String key) {
        Object value = config.get(key);
        if (value == null) {
            throw ConditionParseException.missingField(key);
        }
        if (!(value instanceof Map)) {
            throw ConditionParseException.invalidType(key, "Map", value.getClass().getSimpleName());
        }
        return (Map<String, Object>) value;
    }
    
    /**
     * Converts plain Object from YAML to DataValue.
     */
    @SuppressWarnings("unchecked")
    private DataValue convertObjectToDataValue(Object obj) {
        if (obj == null) return DataValue.of("");
        if (obj instanceof String s) return DataValue.of(s);
        if (obj instanceof Integer i) return DataValue.of(i);
        if (obj instanceof Long l) return DataValue.of(l);
        if (obj instanceof Double d) return DataValue.of(d);
        if (obj instanceof Float f) return DataValue.of(f.doubleValue());
        if (obj instanceof Boolean b) return DataValue.of(b);
        if (obj instanceof List<?> list) {
            List<DataValue> values = list.stream()
                .map(this::convertObjectToDataValue)
                .toList();
            return DataValue.of(values);
        }
        if (obj instanceof Map<?, ?> map) {
            Map<String, DataValue> values = new java.util.HashMap<>();
            map.forEach((k, v) -> {
                if (k instanceof String key) {
                    values.put(key, convertObjectToDataValue(v));
                }
            });
            return DataValue.of(values);
        }
        return DataValue.of(obj.toString());
    }
}
