package org.iis.designpatterns.observer;

import org.iis.designpatterns.observer.display.HumidityDisplay;
import org.iis.designpatterns.observer.display.TemperatureDisplay;
import org.iis.designpatterns.observer.display.WeatherStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Full integration tests for the Observer pattern.
 *
 * <p>Unlike {@link WeatherStationIntegrationTest}, these tests exercise the complete
 * chain with no mocks: a real {@link WeatherStation} collaborates with real
 * {@link TemperatureDisplay}, {@link HumidityDisplay}, and {@link WeatherStats}
 * instances. Assertions are state-based — they check the final values held by each
 * observer after the station has published its measurements.
 *
 * <p>These tests complement the top-down mock tests by verifying that the concrete
 * observer implementations integrate correctly with the subject end-to-end.
 *
 * @see WeatherStation
 * @see WeatherStationIT
 */
@DisplayName("Full integration tests for the Observer pattern")
class ObserverPatternIT {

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

        station.registerObserver(tempDisplay);
        station.registerObserver(humDisplay);
        station.registerObserver(stats);
    }

    @Nested
    @DisplayName("When all observers are subscribed for multiple measurements")
    class AllObserversSubscribed {

        @Test
        @DisplayName("given two measurements, when checking temperature display, then last value is shown")
        void givenTwoMeasurements_whenCheckingTemperatureDisplay_thenLastValueIsShown() {
            // Act
            station.setMeasurements(10.0f, 50.0f);
            station.setMeasurements(20.0f, 60.0f);

            // Assert
            assertEquals(20.0f, tempDisplay.getTemperature(), 0.001f);
        }

        @Test
        @DisplayName("given two measurements, when checking humidity display, then last value is shown")
        void givenTwoMeasurements_whenCheckingHumidityDisplay_thenLastValueIsShown() {
            // Act
            station.setMeasurements(10.0f, 50.0f);
            station.setMeasurements(20.0f, 60.0f);

            // Assert
            assertEquals(60.0f, humDisplay.getHumidity(), 0.001f);
        }

        @Test
        @DisplayName("given three measurements, when checking stats, then average min and max are correct")
        void givenThreeMeasurements_whenCheckingStats_thenAverageMinAndMaxAreCorrect() {
            // Act
            station.setMeasurements(10.0f, 50.0f);
            station.setMeasurements(20.0f, 60.0f);
            station.setMeasurements(30.0f, 70.0f);

            // Assert
            assertEquals(20.0f, stats.getAverageTemperature(), 0.001f);
            assertEquals(10.0f, stats.getMinTemperature(), 0.001f);
            assertEquals(30.0f, stats.getMaxTemperature(), 0.001f);
        }
    }

    @Nested
    @DisplayName("When an observer unsubscribes mid-session")
    class ObserverUnsubscribesMidSession {

        @Test
        @DisplayName("given humidity display unsubscribed after first measurement, then it retains only the first value")
        void givenHumidityDisplayUnsubscribed_whenSecondMeasurementSet_thenFirstValueRetained() {
            // Arrange
            station.setMeasurements(15.0f, 55.0f);
            station.removeObserver(humDisplay);

            // Act
            station.setMeasurements(25.0f, 80.0f);

            // Assert — humDisplay was not notified of the second measurement
            assertEquals(55.0f, humDisplay.getHumidity(), 0.001f);
            // while tempDisplay and stats did receive it
            assertEquals(25.0f, tempDisplay.getTemperature(), 0.001f);
            assertEquals(2, stats.getReadingCount());
        }

        @Test
        @DisplayName("given stats unsubscribed after two readings, when third measurement set, then reading count stays at two")
        void givenStatsUnsubscribedAfterTwoReadings_whenThirdMeasurementSet_thenReadingCountStaysAtTwo() {
            // Arrange
            station.setMeasurements(10.0f, 50.0f);
            station.setMeasurements(20.0f, 60.0f);
            station.removeObserver(stats);

            // Act
            station.setMeasurements(30.0f, 70.0f);

            // Assert
            assertEquals(2, stats.getReadingCount());
            assertEquals(15.0f, stats.getAverageTemperature(), 0.001f);
        }
    }
}
