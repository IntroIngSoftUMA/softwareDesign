package org.iis.solid.dependenceinversion.withdip;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Unit tests for class ImprovedSwitch")
class ImprovedSwitchTest {

    private SpySwitchable spyDevice;

    @BeforeEach
    void setUp() {
        spyDevice = new SpySwitchable();
    }

    @Nested
    @DisplayName("When constructing ImprovedSwitch")
    class Construction {

        @Test
        @DisplayName("given null device, when constructing, then IllegalArgumentException is thrown")
        void givenNullDevice_whenConstructing_thenIllegalArgumentExceptionIsThrown() {
            // Arrange
            Executable executable = () -> new ImprovedSwitch(null);

            // Act & Assert
            assertThrows(IllegalArgumentException.class, executable);
        }

        @Test
        @DisplayName("given valid device, when constructing, then instance is created successfully")
        void givenValidDevice_whenConstructing_thenInstanceIsCreatedSuccessfully() {
            // Arrange & Act
            ImprovedSwitch result = new ImprovedSwitch(spyDevice);

            // Assert
            assertNotNull(result);
        }
    }

    @Nested
    @DisplayName("When operating the switch")
    class Operate {

        private ImprovedSwitch improvedSwitch;

        @BeforeEach
        void setUp() {
            improvedSwitch = new ImprovedSwitch(spyDevice);
        }

        @Test
        @DisplayName("given a connected device, when operating, then exactly one of turnOn or turnOff is called")
        void givenConnectedDevice_whenOperating_thenExactlyOneInteractionOccurs() {
            // Arrange is done in setUp

            // Act
            improvedSwitch.operate();

            // Assert
            assertEquals(1, spyDevice.totalCallCount());
        }

        @Test
        @DisplayName("given a connected device, when operating, then turnOn and turnOff are never both called")
        void givenConnectedDevice_whenOperating_thenTurnOnAndTurnOffAreNeverBothCalled() {
            // Arrange is done in setUp

            // Act
            improvedSwitch.operate();

            // Assert
            assertEquals(0, spyDevice.turnOnCount * spyDevice.turnOffCount);
        }
    }

    private static class SpySwitchable implements Switchable {

        int turnOnCount = 0;
        int turnOffCount = 0;

        @Override
        public void turnOn() {
            turnOnCount++;
        }

        @Override
        public void turnOff() {
            turnOffCount++;
        }

        int totalCallCount() {
            return turnOnCount + turnOffCount;
        }
    }
}
