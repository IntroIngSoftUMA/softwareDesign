package org.iis.solid.openclosed.withocp;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class AreaCalculator")
class AreaCalculatorTest {

    private static final double DELTA = 1e-9;

    private AreaCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new AreaCalculator();
    }

    @Nested
    @DisplayName("When calculating total area")
    class CalculateTotalArea {

        @Test
        @DisplayName("given a single circle, when calculating total area, then correct area is returned")
        void givenSingleCircle_whenCalculatingTotalArea_thenCorrectAreaIsReturned() {
            // Arrange
            List<Shape> shapes = List.of(new Circle(1.0));

            // Act
            double result = calculator.calculateTotalArea(shapes);

            // Assert
            assertEquals(Math.PI, result, DELTA);
        }

        @Test
        @DisplayName("given a single rectangle, when calculating total area, then correct area is returned")
        void givenSingleRectangle_whenCalculatingTotalArea_thenCorrectAreaIsReturned() {
            // Arrange
            List<Shape> shapes = List.of(new Rectangle(4.0, 6.0));

            // Act
            double result = calculator.calculateTotalArea(shapes);

            // Assert
            assertEquals(24.0, result, DELTA);
        }

        @Test
        @DisplayName("given a single triangle, when calculating total area, then correct area is returned")
        void givenSingleTriangle_whenCalculatingTotalArea_thenCorrectAreaIsReturned() {
            // Arrange
            List<Shape> shapes = List.of(new Triangle(3.0, 8.0));

            // Act
            double result = calculator.calculateTotalArea(shapes);

            // Assert
            assertEquals(12.0, result, DELTA);
        }

        @Test
        @DisplayName("given circle rectangle and triangle, when calculating total area, then sum of all areas is returned")
        void givenCircleRectangleAndTriangle_whenCalculatingTotalArea_thenSumOfAllAreasIsReturned() {
            // Arrange
            List<Shape> shapes = List.of(
                new Circle(1.0),        // π
                new Rectangle(4.0, 6.0), // 24
                new Triangle(3.0, 8.0)   // 12
            );

            // Act
            double result = calculator.calculateTotalArea(shapes);

            // Assert
            assertEquals(Math.PI + 24.0 + 12.0, result, DELTA);
        }

        @Test
        @DisplayName("given empty list, when calculating total area, then zero is returned")
        void givenEmptyList_whenCalculatingTotalArea_thenZeroIsReturned() {
            // Arrange
            List<Shape> shapes = List.of();

            // Act
            double result = calculator.calculateTotalArea(shapes);

            // Assert
            assertEquals(0.0, result, DELTA);
        }
    }
}
