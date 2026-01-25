package com.argonathsystems.framework.condition.debug;

import com.argonathsystems.framework.condition.Condition;
import com.argonathsystems.framework.condition.ConditionContext;
import com.argonathsystems.framework.condition.composite.CompositeCondition;

/**
 * Debug evaluator that traces condition evaluation.
 * 
 * <p>Wraps condition evaluation to capture detailed timing and result
 * information for debugging and performance analysis.
 * 
 * <h2>Usage</h2>
 * <pre>{@code
 * DebugConditionEvaluator<PlayerConditionContext> debugger = new DebugConditionEvaluator<>();
 * 
 * EvaluationTrace trace = debugger.evaluate(condition, context);
 * 
 * System.out.println(trace.toPrettyString());
 * // Output:
 * // ✓ all (0.50ms)
 * //   ✓ Level >= 20 (0.10ms)
 * //   ✓ Has item: dungeon_key x1 (0.20ms)
 * //   ✓ not (0.20ms)
 * //     ✗ Has flag: dungeon_cooldown (0.10ms)
 * }</pre>
 * 
 * @param <C> The condition context type
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
public class DebugConditionEvaluator<C extends ConditionContext> {

    private long slowConditionThresholdNanos = 10_000_000; // 10ms

    /**
     * Create a new debug evaluator.
     */
    public DebugConditionEvaluator() {
    }

    /**
     * Set the threshold for slow condition warnings.
     * 
     * @param thresholdMillis Threshold in milliseconds
     * @return this evaluator for method chaining
     */
    public DebugConditionEvaluator<C> withSlowConditionThreshold(long thresholdMillis) {
        this.slowConditionThresholdNanos = thresholdMillis * 1_000_000;
        return this;
    }

    /**
     * Evaluate a condition and capture a trace.
     * 
     * @param condition The condition to evaluate
     * @param context The evaluation context
     * @return The evaluation trace containing result and timing
     */
    public EvaluationTrace evaluate(Condition<C> condition, C context) {
        EvaluationTrace trace = new EvaluationTrace(condition.getType());
        evaluateWithTrace(condition, context, trace);
        return trace;
    }

    /**
     * Evaluate and also return the boolean result.
     * 
     * @param condition The condition to evaluate
     * @param context The evaluation context
     * @return The evaluation result with trace
     */
    public EvaluationResult<C> evaluateWithResult(Condition<C> condition, C context) {
        EvaluationTrace trace = evaluate(condition, context);
        return new EvaluationResult<>(trace.getResult(), trace);
    }

    private void evaluateWithTrace(Condition<C> condition, C context, EvaluationTrace trace) {
        long startTime = System.nanoTime();

        // First evaluate children for composite conditions
        if (condition instanceof CompositeCondition<C> composite) {
            for (Condition<C> child : composite.getChildren()) {
                EvaluationTrace childTrace = new EvaluationTrace(child.getType());
                evaluateWithTrace(child, context, childTrace);
                trace.addChild(childTrace);
            }
        }

        // Evaluate the condition
        boolean result = condition.evaluate(context);

        // Capture timing
        long endTime = System.nanoTime();
        trace.setDurationNanos(endTime - startTime);
        trace.setResult(result);
        trace.setDescription(condition.getDescription());
    }

    /**
     * Check if a trace contains slow conditions.
     * 
     * @param trace The trace to check
     * @return {@code true} if any condition exceeded the threshold
     */
    public boolean hasSlowConditions(EvaluationTrace trace) {
        if (trace.getDurationNanos() > slowConditionThresholdNanos) {
            return true;
        }
        for (EvaluationTrace child : trace.getChildren()) {
            if (hasSlowConditions(child)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Result holder for evaluation with trace.
     * 
     * @param <C> The context type
     */
    public record EvaluationResult<C extends ConditionContext>(
        boolean result,
        EvaluationTrace trace
    ) {}
}
