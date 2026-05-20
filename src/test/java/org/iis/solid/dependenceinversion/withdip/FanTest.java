package org.iis.solid.dependenceinversion.withdip;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class Fan")
class FanTest {

    private Fan fan;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        fan = new Fan();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("given a Fan, when turnOn is called, then 'Fan: Started rotating' is printed")
    void givenFan_whenTurnOnIsCalled_thenFanStartedRotatingIsPrinted() {
        // Arrange is done in setUp

        // Act
        fan.turnOn();

        // Assert
        assertEquals("Fan: Started rotating", outputStream.toString().trim());
    }

    @Test
    @DisplayName("given a Fan, when turnOff is called, then 'Fan: Stopped rotating' is printed")
    void givenFan_whenTurnOffIsCalled_thenFanStoppedRotatingIsPrinted() {
        // Arrange is done in setUp

        // Act
        fan.turnOff();

        // Assert
        assertEquals("Fan: Stopped rotating", outputStream.toString().trim());
    }
}
