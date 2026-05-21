package org.iis.solid.openclosed.withocp;

/**
 * A rectangle shape that computes its own area.
 *
 * <p>This class implements {@link Shape} and encapsulates the rectangle area formula
 * ({@code width × height}). The {@link AreaCalculator} does not need to know that
 * this is a rectangle — it simply calls {@link #area()}.
 *
 * @see Shape
 * @see AreaCalculator
 */
public class Rectangle implements Shape {

  /** The width of the rectangle. */
  private final double width;

  /** The height of the rectangle. */
  private final double height;

  /**
   * Creates a new rectangle with the given dimensions.
   *
   * @param width  the width of the rectangle; must be positive
   * @param height the height of the rectangle; must be positive
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle ({@code width × height}).
   *
   * @return the area of the rectangle
   */
  @Override
  public double area() {
    return width * height;
  }
}
