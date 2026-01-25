package com.argonathsystems.framework.condition.debug;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents the result of a traced condition evaluation.
 * 
 * <p>Captures detailed information about how a condition was evaluated,
 * including timing, result, and child evaluations for composite conditions.
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public final class EvaluationTrace {

    private final String conditionType;
    private String description;
    private boolean result;
    private long durationNanos;
    private final List<EvaluationTrace> children;

    /**
     * Create a new evaluation trace.
     * 
     * @param conditionType The condition type identifier
     */
    public EvaluationTrace(String conditionType) {
        this.conditionType = conditionType;
        this.children = new ArrayList<>();
    }

    /**
     * Get the condition type.
     * 
     * @return The type identifier
     */
    public String getConditionType() {
        return conditionType;
    }

    /**
     * Get the condition description.
     * 
     * @return The description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the condition description.
     * 
     * @param description The description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get the evaluation result.
     * 
     * @return {@code true} if condition passed
     */
    public boolean getResult() {
        return result;
    }

    /**
     * Set the evaluation result.
     * 
     * @param result The result
     */
    public void setResult(boolean result) {
        this.result = result;
    }

    /**
     * Get the evaluation duration in nanoseconds.
     * 
     * @return Duration in nanoseconds
     */
    public long getDurationNanos() {
        return durationNanos;
    }

    /**
     * Set the evaluation duration.
     * 
     * @param durationNanos Duration in nanoseconds
     */
    public void setDurationNanos(long durationNanos) {
        this.durationNanos = durationNanos;
    }

    /**
     * Get the duration in milliseconds.
     * 
     * @return Duration in milliseconds
     */
    public double getDurationMillis() {
        return durationNanos / 1_000_000.0;
    }

    /**
     * Get child traces.
     * 
     * @return Unmodifiable list of child traces
     */
    public List<EvaluationTrace> getChildren() {
        return Collections.unmodifiableList(children);
    }

    /**
     * Add a child trace.
     * 
     * @param child The child trace
     */
    public void addChild(EvaluationTrace child) {
        children.add(child);
    }

    /**
     * Check if this trace has children.
     * 
     * @return {@code true} if there are child traces
     */
    public boolean hasChildren() {
        return !children.isEmpty();
    }

    /**
     * Format the trace as a pretty-printed tree.
     * 
     * @return Formatted string representation
     */
    public String toPrettyString() {
        StringBuilder sb = new StringBuilder();
        appendPrettyString(sb, 0);
        return sb.toString();
    }

    private void appendPrettyString(StringBuilder sb, int depth) {
        String indent = "  ".repeat(depth);
        String marker = result ? "✓" : "✗";
        String time = String.format("%.2fms", getDurationMillis());
        
        sb.append(indent)
          .append(marker)
          .append(" ")
          .append(description != null ? description : conditionType)
          .append(" (")
          .append(time)
          .append(")\n");
        
        for (EvaluationTrace child : children) {
            child.appendPrettyString(sb, depth + 1);
        }
    }

    /**
     * Get the total number of conditions evaluated (including this one).
     * 
     * @return Total condition count
     */
    public int getTotalConditionCount() {
        int count = 1;
        for (EvaluationTrace child : children) {
            count += child.getTotalConditionCount();
        }
        return count;
    }

    /**
     * Get the count of failed conditions.
     * 
     * @return Failed condition count
     */
    public int getFailedConditionCount() {
        int count = result ? 0 : 1;
        for (EvaluationTrace child : children) {
            count += child.getFailedConditionCount();
        }
        return count;
    }

    @Override
    public String toString() {
        return String.format("EvaluationTrace{type=%s, result=%s, duration=%.2fms, children=%d}",
            conditionType, result, getDurationMillis(), children.size());
    }
}
