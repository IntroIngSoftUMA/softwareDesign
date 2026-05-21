package org.iis.solid.openclosed.withocp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class Rectangle")
class RectangleTest {

    private static final double DELTA = 1e-9;

    @Nested
    @DisplayName("When computing the area")
    class ComputeArea {

        @Test
        @DisplayName("given width 4 and height 6, when computing area, then area equals 24")
        void givenWidthFourAndHeightSix_whenComputingArea_thenAreaEqualsTwentyFour() {
            // Arrange
            Rectangle rectangle = new Rectangle(4.0, 6.0);

            // Act & Assert
            assertEquals(24.0, rectangle.area(), DELTA);
        }

        @Test
        @DisplayName("given width 1 and height 1, when computing area, then area equals 1")
        void givenWidthOneAndHeightOne_whenComputingArea_thenAreaEqualsOne() {
            // Arrange
            Rectangle rectangle = new Rectangle(1.0, 1.0);

            // Act & Assert
            assertEquals(1.0, rectangle.area(), DELTA);
        }
    }
}
