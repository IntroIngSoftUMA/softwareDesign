package org.iis.designpatterns.factory.vehicle;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class Truck")
class TruckTest {

    private Truck truck;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        truck = new Truck();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("given a Truck, when drive is called, then 'Driving a truck' is printed")
    void givenTruck_whenDriveIsCalled_thenDrivingATruckIsPrinted() {
        // Arrange is done in setUp

        // Act
        truck.drive();

        // Assert
        assertEquals("Driving a truck", outputStream.toString().trim());
    }
}
