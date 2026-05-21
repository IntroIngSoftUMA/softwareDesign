package org.iis.solid.openclosed.withocp;

/**
 * A circle shape that computes its own area.
 *
 * <p>This class implements {@link Shape} and encapsulates the circle area formula
 * ({@code π × r²}). The {@link AreaCalculator} does not need to know that this is
 * a circle — it simply calls {@link #area()}.
 *
 * @see Shape
 * @see AreaCalculator
 */
public class Circle implements Shape {

  /** The radius of the circle. */
  private final double radius;

  /**
   * Creates a new circle with the given radius.
   *
   * @param radius the radius of the circle; must be positive
   */
  public Circle(double radius) {
    this.radius = radius;
  }

  /**
   * Returns the area of this circle ({@code π × radius²}).
   *
   * @return the area of the circle
   */
  @Override
  public double area() {
    return Math.PI * radius * radius;
  }
}
