/**
 * Condition Framework - Generic, composable condition evaluation library.
 * 
 * <p>This package provides the core condition evaluation infrastructure
 * for building complex conditional logic without boilerplate code.
 * 
 * <h2>Key Components</h2>
 * <ul>
 *   <li>{@link com.argonathsystems.framework.condition.Condition} - Core condition interface</li>
 *   <li>{@link com.argonathsystems.framework.condition.ConditionContext} - Evaluation context</li>
 *   <li>{@link com.argonathsystems.framework.condition.Conditions} - Factory for built-in conditions</li>
 * </ul>
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * Condition<PlayerConditionContext> canEnter = Conditions.hasLevel(20)
 *     .and(Conditions.hasItem("key", 1))
 *     .and(Conditions.inZone("dungeon_entrance"));
 * 
 * PlayerConditionContext ctx = PlayerConditionContext.builder(player).build();
 * if (canEnter.evaluate(ctx)) {
 *     openDoor();
 * }
 * }</pre>
 * 
 * @author argonathsystems Team
 * @version 1.0.0
 * @since 1.0.0
 */
package com.argonathsystems.framework.condition;
