package org.iis.solid.openclosed.withocp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class Circle")
class CircleTest {

    private static final double DELTA = 1e-9;

    @Nested
    @DisplayName("When computing the area")
    class ComputeArea {

        @Test
        @DisplayName("given radius 1, when computing area, then area equals π")
        void givenRadiusOne_whenComputingArea_thenAreaEqualsPI() {
            // Arrange
            Circle circle = new Circle(1.0);

            // Act & Assert
            assertEquals(Math.PI, circle.area(), DELTA);
        }

        @Test
        @DisplayName("given radius 5, when computing area, then area equals 25π")
        void givenRadiusFive_whenComputingArea_thenAreaEqualesTwentyFivePI() {
            // Arrange
            Circle circle = new Circle(5.0);

            // Act & Assert
            assertEquals(25.0 * Math.PI, circle.area(), DELTA);
        }
    }
}
