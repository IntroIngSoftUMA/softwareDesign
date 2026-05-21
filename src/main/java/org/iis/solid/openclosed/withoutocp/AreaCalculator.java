package org.iis.solid.openclosed.withoutocp;

import java.util.List;

/**
 * Calculates the total area of a collection of shapes — without applying the
 * Open/Closed Principle.
 *
 * <p>This implementation violates the Open/Closed Principle: to support a new shape type
 * (e.g. {@code Triangle}), this method must be <strong>modified</strong>. Every new shape
 * requires a new {@code else if} branch, making the class fragile and hard to maintain.
 *
 * <p>Problems with this approach:
 * <ul>
 *   <li>The class is not closed for modification — each new shape breaks this file.</li>
 *   <li>The class is not open for extension — new behaviour cannot be added without
 *       changing existing code.</li>
 *   <li>Bugs in one branch can silently skip unrecognised shapes (no error for unknown
 *       types).</li>
 * </ul>
 *
 * @see Shape
 * @see Circle
 * @see Rectangle
 */
public class AreaCalculator {

  /**
   * Returns the sum of the areas of all shapes in the list.
   *
   * <p>Each concrete type is handled with an explicit {@code instanceof} check.
   * Unknown subtypes are silently ignored — another symptom of the design smell.
   *
   * @param shapes the list of shapes whose areas are to be summed
   * @return the total area
   */
  public double calculateTotalArea(List<Shape> shapes) {
    double total = 0.0;

    for (Shape shape : shapes) {
      if (shape instanceof Circle) {
        // Must know the concrete type to compute its area (violates OCP)
        Circle c = (Circle) shape;
        total += Math.PI * c.getRadius() * c.getRadius();
      } else if (shape instanceof Rectangle) {
        // Must know the concrete type to compute its area (violates OCP)
        Rectangle r = (Rectangle) shape;
        total += r.getWidth() * r.getHeight();
      }
      // Adding Triangle here would require modifying this method (violates OCP)
    }

    return total;
  }
}
