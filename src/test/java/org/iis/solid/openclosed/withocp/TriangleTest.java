package org.iis.solid.openclosed.withocp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class Triangle")
class TriangleTest {

    private static final double DELTA = 1e-9;

    @Nested
    @DisplayName("When computing the area")
    class ComputeArea {

        @Test
        @DisplayName("given base 3 and height 8, when computing area, then area equals 12")
        void givenBaseThreeAndHeightEight_whenComputingArea_thenAreaEqualsTwelve() {
            // Arrange
            Triangle triangle = new Triangle(3.0, 8.0);

            // Act & Assert
            assertEquals(12.0, triangle.area(), DELTA);
        }

        @Test
        @DisplayName("given base 6 and height 4, when computing area, then area equals 12")
        void givenBaseSixAndHeightFour_whenComputingArea_thenAreaEqualsTwelve() {
            // Arrange
            Triangle triangle = new Triangle(6.0, 4.0);

            // Act & Assert
            assertEquals(12.0, triangle.area(), DELTA);
        }
    }
}
