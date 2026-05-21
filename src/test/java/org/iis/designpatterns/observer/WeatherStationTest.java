package org.iis.designpatterns.observer;

import org.iis.designpatterns.observer.display.HumidityDisplay;
import org.iis.designpatterns.observer.display.TemperatureDisplay;
import org.iis.designpatterns.observer.display.WeatherStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Unit tests for class WeatherStation")
class WeatherStationTest {

    private WeatherStation station;
    private TemperatureDisplay tempDisplay;
    private HumidityDisplay humDisplay;
    private WeatherStats stats;

    @BeforeEach
    void setUp() {
        station = new WeatherStation();
        tempDisplay = new TemperatureDisplay();
        humDisplay = new HumidityDisplay();
        stats = new WeatherStats();
    }

    @Nested
    @DisplayName("When registering observers")
    class RegisterObserver {

        @Test
        @DisplayName("given a registered observer, when measurements are set, then observer is notified")
        void givenRegisteredObserver_whenMeasurementsAreSet_thenObserverIsNotified() {
            // Arrange
            station.registerObserver(tempDisplay);

            // Act
            station.setMeasurements(20.0f, 60.0f);

            // Assert
            assertEquals(20.0f, tempDisplay.getTemperature(), 0.001f);
        }

        @Test
        @DisplayName("given multiple registered observers, when measurements are set, then all observers are notified")
        void givenMultipleRegisteredObservers_whenMeasurementsAreSet_thenAllObserversAreNotified() {
            // Arrange
            station.registerObserver(tempDisplay);
            station.registerObserver(humDisplay);

            // Act
            station.setMeasurements(25.0f, 75.0f);

            // Assert
            assertEquals(25.0f, tempDisplay.getTemperature(), 0.001f);
            assertEquals(75.0f, humDisplay.getHumidity(), 0.001f);
        }
    }

    @Nested
    @DisplayName("When removing observers")
    class RemoveObserver {

        @Test
        @DisplayName("given a removed observer, when measurements are set, then removed observer is not notified")
        void givenRemovedObserver_whenMeasurementsAreSet_thenRemovedObserverIsNotNotified() {
            // Arrange
            station.registerObserver(tempDisplay);
            station.setMeasurements(20.0f, 60.0f);
            station.removeObserver(tempDisplay);

            // Act
            station.setMeasurements(30.0f, 80.0f);

            // Assert — temperature display still holds the value from the first update
            assertEquals(20.0f, tempDisplay.getTemperature(), 0.001f);
        }

        @Test
        @DisplayName("given one of two observers removed, when measurements are set, then only remaining observer is notified")
        void givenOneOfTwoObserversRemoved_whenMeasurementsAreSet_thenOnlyRemainingObserverIsNotified() {
            // Arrange
            station.registerObserver(tempDisplay);
            station.registerObserver(humDisplay);
            station.removeObserver(humDisplay);

            // Act
            station.setMeasurements(22.0f, 55.0f);

            // Assert
            assertEquals(22.0f, tempDisplay.getTemperature(), 0.001f);
            assertEquals(0.0f, humDisplay.getHumidity(), 0.001f); // never updated
        }
    }

    @Nested
    @DisplayName("When reading current measurements")
    class GetMeasurements {

        @Test
        @DisplayName("given new measurements, when getting temperature, then correct value is returned")
        void givenNewMeasurements_whenGettingTemperature_thenCorrectValueIsReturned() {
            // Act
            station.setMeasurements(18.5f, 40.0f);

            // Assert
            assertEquals(18.5f, station.getTemperature(), 0.001f);
        }

        @Test
        @DisplayName("given new measurements, when getting humidity, then correct value is returned")
        void givenNewMeasurements_whenGettingHumidity_thenCorrectValueIsReturned() {
            // Act
            station.setMeasurements(18.5f, 40.0f);

            // Assert
            assertEquals(40.0f, station.getHumidity(), 0.001f);
        }
    }
}
