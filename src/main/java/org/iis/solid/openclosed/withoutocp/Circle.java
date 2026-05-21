package org.iis.solid.openclosed.withoutocp;

/**
 * A circle shape in the {@code withoutocp} package.
 *
 * <p>This class holds only data (radius). It does not expose an {@code area()} method;
 * instead, the area calculation is handled externally by {@link AreaCalculator}, which
 * must know the concrete type of every shape it processes.
 *
 * @see Shape
 * @see AreaCalculator
 */
public class Circle extends Shape {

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
   * Returns the radius of the circle.
   *
   * @return the radius
   */
  public double getRadius() {
    return radius;
  }
}
