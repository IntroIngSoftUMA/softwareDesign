package org.iis.designpatterns.factory.vehicle;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class Motorcycle")
class MotorcycleTest {

    private Motorcycle motorcycle;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        motorcycle = new Motorcycle();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("given a Motorcycle, when drive is called, then 'Riding a motorcycle' is printed")
    void givenMotorcycle_whenDriveIsCalled_thenRidingAMotorcycleIsPrinted() {
        // Arrange is done in setUp

        // Act
        motorcycle.drive();

        // Assert
        assertEquals("Riding a motorcycle", outputStream.toString().trim());
    }
}
