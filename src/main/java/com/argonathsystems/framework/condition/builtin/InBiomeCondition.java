package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player is in a specific biome.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class InBiomeCondition implements Condition<PlayerConditionContext> {

    private final String biome;

    /**
     * Create a new biome check condition.
     * 
     * @param biome The biome name
     */
    public InBiomeCondition(String biome) {
        this.biome = Objects.requireNonNull(biome, "Biome cannot be null");
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return biome.equalsIgnoreCase(context.getCurrentBiome());
    }

    @Override
    public String getType() {
        return "in_biome";
    }

    @Override
    public String getDescription() {
        return String.format("In biome: %s", biome);
    }

    /**
     * Get the required biome.
     * 
     * @return The biome name
     */
    public String getBiome() {
        return biome;
    }
}
