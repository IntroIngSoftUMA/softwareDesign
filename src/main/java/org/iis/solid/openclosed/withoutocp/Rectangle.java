package org.iis.solid.openclosed.withoutocp;

/**
 * A rectangle shape in the {@code withoutocp} package.
 *
 * <p>This class holds only data (width and height). It does not expose an {@code area()}
 * method; instead, the area calculation is handled externally by {@link AreaCalculator},
 * which must know the concrete type of every shape it processes.
 *
 * @see Shape
 * @see AreaCalculator
 */
public class Rectangle extends Shape {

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
   * Returns the width of the rectangle.
   *
   * @return the width
   */
  public double getWidth() {
    return width;
  }

  /**
   * Returns the height of the rectangle.
   *
   * @return the height
   */
  public double getHeight() {
    return height;
  }
}
