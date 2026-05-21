package org.iis.solid.openclosed.withoutocp;

/**
 * Abstract base class for shapes in the {@code withoutocp} package.
 *
 * <p>This class intentionally does <strong>not</strong> declare an {@code area()} method.
 * Because no common abstraction for computing area exists, the {@link AreaCalculator} is
 * forced to inspect every concrete subtype individually — a direct violation of the
 * Open/Closed Principle.
 *
 * <p>Consequence: every time a new shape is added, {@link AreaCalculator} must be
 * modified to handle it.
 *
 * @see AreaCalculator
 * @see Circle
 * @see Rectangle
 */
public abstract class Shape {
  // No area() method — forces AreaCalculator to know every concrete subtype (violates OCP)
}
