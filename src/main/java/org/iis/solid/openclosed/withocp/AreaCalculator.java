package org.iis.solid.openclosed.withocp;

import java.util.List;

/**
 * Calculates the total area of a collection of shapes — applying the Open/Closed Principle.
 *
 * <p>This class is <strong>open for extension</strong>: any new shape can be added simply
 * by creating a class that implements {@link Shape}. It is <strong>closed for
 * modification</strong>: this file never needs to change when a new shape type is introduced.
 *
 * <p>Compare with {@link org.iis.solid.openclosed.withoutocp.AreaCalculator}, which must
 * be modified for every new shape.
 *
 * @see Shape
 * @see Circle
 * @see Rectangle
 * @see Triangle
 */
public class AreaCalculator {

  /**
   * Returns the sum of the areas of all shapes in the list.
   *
   * <p>Each shape computes its own area via {@link Shape#area()}. This method has no
   * knowledge of any concrete shape type and will work correctly with any future
   * {@link Shape} implementation.
   *
   * @param shapes the list of shapes whose areas are to be summed
   * @return the total area
   */
  public double calculateTotalArea(List<Shape> shapes) {
    double total = 0.0;
    for (Shape shape : shapes) {
      total += shape.area(); // each shape knows how to compute its own area
    }
    return total;
  }
}
