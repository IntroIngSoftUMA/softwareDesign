package org.iis.solid.dependenceinversion.withdip;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class ImprovedLightBulb")
class ImprovedLightBulbTest {

    private ImprovedLightBulb lightBulb;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        lightBulb = new ImprovedLightBulb();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("given an ImprovedLightBulb, when turnOn is called, then 'ImprovedLightBulb: Bulb turned on' is printed")
    void givenImprovedLightBulb_whenTurnOnIsCalled_thenBulbTurnedOnIsPrinted() {
        // Arrange is done in setUp

        // Act
        lightBulb.turnOn();

        // Assert
        assertEquals("ImprovedLightBulb: Bulb turned on", outputStream.toString().trim());
    }

    @Test
    @DisplayName("given an ImprovedLightBulb, when turnOff is called, then 'ImprovedLightBulb: Bulb turned off' is printed")
    void givenImprovedLightBulb_whenTurnOffIsCalled_thenBulbTurnedOffIsPrinted() {
        // Arrange is done in setUp

        // Act
        lightBulb.turnOff();

        // Assert
        assertEquals("ImprovedLightBulb: Bulb turned off", outputStream.toString().trim());
    }
}
