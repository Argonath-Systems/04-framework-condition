package com.argonathsystems.framework.condition.builtin;

import java.util.Objects;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.PlayerConditionContext;

/**
 * Condition that checks if a player has enough currency.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class HasCurrencyCondition implements Condition<PlayerConditionContext> {

    private final String currency;
    private final long amount;

    /**
     * Create a new currency check condition.
     * 
     * @param currency The currency type
     * @param amount The required amount
     */
    public HasCurrencyCondition(String currency, long amount) {
        this.currency = Objects.requireNonNull(currency, "Currency cannot be null");
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        this.amount = amount;
    }

    @Override
    public boolean evaluate(PlayerConditionContext context) {
        return context.hasCurrency(currency, amount);
    }

    @Override
    public String getType() {
        return "has_currency";
    }

    @Override
    public String getDescription() {
        return String.format("Has currency: %s >= %d", currency, amount);
    }

    /**
     * Get the currency type.
     * 
     * @return The currency identifier
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Get the required amount.
     * 
     * @return The amount
     */
    public long getAmount() {
        return amount;
    }
}
