package org.iis.solid.openclosed.withocp;

/**
 * A triangle shape that computes its own area.
 *
 * <p>This class was added <strong>without modifying</strong> {@link AreaCalculator}
 * — which is precisely what the Open/Closed Principle requires. Implementing
 * {@link Shape} is all that is needed for the calculator to handle triangles.
 *
 * <p>The area formula used is {@code ½ × base × height}.
 *
 * @see Shape
 * @see AreaCalculator
 */
public class Triangle implements Shape {

  /** The base length of the triangle. */
  private final double base;

  /** The perpendicular height of the triangle. */
  private final double height;

  /**
   * Creates a new triangle with the given base and height.
   *
   * @param base   the base length of the triangle; must be positive
   * @param height the perpendicular height of the triangle; must be positive
   */
  public Triangle(double base, double height) {
    this.base = base;
    this.height = height;
  }

  /**
   * Returns the area of this triangle ({@code ½ × base × height}).
   *
   * @return the area of the triangle
   */
  @Override
  public double area() {
    return 0.5 * base * height;
  }
}
