package org.iis.designpatterns.factory.vehicle;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class Car")
class CarTest {

    private Car car;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        car = new Car();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("given a Car, when drive is called, then 'Driving a car' is printed")
    void givenCar_whenDriveIsCalled_thenDrivingACarIsPrinted() {
        // Arrange is done in setUp

        // Act
        car.drive();

        // Assert
        assertEquals("Driving a car", outputStream.toString().trim());
    }
}
