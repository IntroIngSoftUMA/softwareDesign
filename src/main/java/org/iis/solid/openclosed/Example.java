package org.iis.solid.openclosed;

import java.util.List;

import org.iis.solid.openclosed.withocp.Circle;
import org.iis.solid.openclosed.withocp.Rectangle;
import org.iis.solid.openclosed.withocp.Triangle;

/**
 * Demonstrates the Open/Closed Principle by contrasting two implementations of an
 * area calculator.
 *
 * <p><strong>Without OCP</strong> ({@code withoutocp}): the calculator uses
 * {@code instanceof} checks for every concrete shape. Adding {@code Triangle} requires
 * modifying {@link org.iis.solid.openclosed.withoutocp.AreaCalculator}.
 *
 * <p><strong>With OCP</strong> ({@code withocp}): each shape implements
 * {@link org.iis.solid.openclosed.withocp.Shape#area()}. The calculator never changes —
 * {@code Triangle} was added without touching a single existing class.
 */
public class Example {

  /**
   * Entry point for the Open/Closed Principle demonstration.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {

    // -------------------------------------------------------------------------
    // Without OCP
    // -------------------------------------------------------------------------
    System.out.println("Without OCP:");

    org.iis.solid.openclosed.withoutocp.AreaCalculator oldCalculator =
        new org.iis.solid.openclosed.withoutocp.AreaCalculator();

    List<org.iis.solid.openclosed.withoutocp.Shape> oldShapes = List.of(
        new org.iis.solid.openclosed.withoutocp.Circle(5.0),
        new org.iis.solid.openclosed.withoutocp.Rectangle(4.0, 6.0)
        // Adding a Triangle here would require modifying AreaCalculator
    );

    System.out.println("Total area: " + oldCalculator.calculateTotalArea(oldShapes));

    // -------------------------------------------------------------------------
    // With OCP
    // -------------------------------------------------------------------------
    System.out.println("\nWith OCP:");

    org.iis.solid.openclosed.withocp.AreaCalculator newCalculator =
        new org.iis.solid.openclosed.withocp.AreaCalculator();

    // Triangle was added without modifying AreaCalculator — OCP respected
    List<org.iis.solid.openclosed.withocp.Shape> newShapes = List.of(
        new Circle(5.0),
        new Rectangle(4.0, 6.0),
        new Triangle(3.0, 8.0)
    );

    System.out.println("Total area: " + newCalculator.calculateTotalArea(newShapes));
  }
}
