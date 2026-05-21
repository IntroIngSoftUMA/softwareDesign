package org.iis.solid.openclosed.withocp;

import org.iis.solid.openclosed.withocp.Circle;
import org.iis.solid.openclosed.withocp.Rectangle;
import org.iis.solid.openclosed.withocp.Triangle;

/**
 * The Shape interface defines the contract for all geometric shapes in the
 * {@code withocp} package.
 *
 * <p>Declaring {@code area()} here is the key design decision that makes
 * {@link AreaCalculator} comply with the Open/Closed Principle: the calculator
 * can work with any shape — present or future — without ever being modified.
 * Adding a new shape means implementing this interface, nothing else.
 *
 * @see AreaCalculator
 * @see Circle
 * @see Rectangle
 * @see Triangle
 */
public interface Shape {

  /**
   * Returns the area of this shape.
   *
   * @return the area, always a non-negative value
   */
  double area();
}
