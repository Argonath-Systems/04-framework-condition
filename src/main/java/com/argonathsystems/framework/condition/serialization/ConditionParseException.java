package com.argonathsystems.framework.condition.serialization;

/**
 * Exception thrown when condition parsing fails.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public class ConditionParseException extends RuntimeException {

    /**
     * Create a new parse exception.
     * 
     * @param message The error message
     */
    public ConditionParseException(String message) {
        super(message);
    }

    /**
     * Create a new parse exception with a cause.
     * 
     * @param message The error message
     * @param cause The underlying cause
     */
    public ConditionParseException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Create a parse exception for a missing required field.
     * 
     * @param fieldName The missing field name
     * @return A new ConditionParseException
     */
    public static ConditionParseException missingField(String fieldName) {
        return new ConditionParseException("Missing required field: " + fieldName);
    }

    /**
     * Create a parse exception for an invalid field type.
     * 
     * @param fieldName The field name
     * @param expectedType The expected type
     * @param actualType The actual type
     * @return A new ConditionParseException
     */
    public static ConditionParseException invalidType(String fieldName, String expectedType, String actualType) {
        return new ConditionParseException(
            String.format("Invalid type for field '%s': expected %s, got %s", fieldName, expectedType, actualType)
        );
    }

    /**
     * Create a parse exception for an unknown condition type.
     * 
     * @param conditionType The unknown type
     * @return A new ConditionParseException
     */
    public static ConditionParseException unknownType(String conditionType) {
        return new ConditionParseException("Unknown condition type: " + conditionType);
    }
}
