package org.iis.designpatterns.observer.display;

import org.iis.designpatterns.observer.WeatherStation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for class WeatherStats")
class WeatherStatsTest {

    private WeatherStats stats;

    @BeforeEach
    void setUp() {
        stats = new WeatherStats();
    }

    @Nested
    @DisplayName("When computing statistics after several readings")
    class ComputeStatistics {

        @Test
        @DisplayName("given multiple readings, when getting average, then correct average is returned")
        void givenMultipleReadings_whenGettingAverage_thenCorrectAverageIsReturned() {
            // Arrange
            stats.update(10.0f, 50.0f);
            stats.update(20.0f, 50.0f);
            stats.update(30.0f, 50.0f);

            // Assert
            assertEquals(20.0f, stats.getAverageTemperature(), 0.001f);
        }

        @Test
        @DisplayName("given multiple readings, when getting minimum, then correct minimum is returned")
        void givenMultipleReadings_whenGettingMinimum_thenCorrectMinimumIsReturned() {
            // Arrange
            stats.update(15.0f, 50.0f);
            stats.update(5.0f, 50.0f);
            stats.update(25.0f, 50.0f);

            // Assert
            assertEquals(5.0f, stats.getMinTemperature(), 0.001f);
        }

        @Test
        @DisplayName("given multiple readings, when getting maximum, then correct maximum is returned")
        void givenMultipleReadings_whenGettingMaximum_thenCorrectMaximumIsReturned() {
            // Arrange
            stats.update(15.0f, 50.0f);
            stats.update(5.0f, 50.0f);
            stats.update(25.0f, 50.0f);

            // Assert
            assertEquals(25.0f, stats.getMaxTemperature(), 0.001f);
        }

        @Test
        @DisplayName("given three readings, when getting reading count, then count equals three")
        void givenThreeReadings_whenGettingReadingCount_thenCountEqualsThree() {
            // Arrange
            stats.update(10.0f, 50.0f);
            stats.update(20.0f, 50.0f);
            stats.update(30.0f, 50.0f);

            // Assert
            assertEquals(3, stats.getReadingCount());
        }
    }

    @Nested
    @DisplayName("When no readings have been received")
    class NoReadings {

        @Test
        @DisplayName("given no readings, when getting average, then zero is returned")
        void givenNoReadings_whenGettingAverage_thenZeroIsReturned() {
            assertEquals(0.0f, stats.getAverageTemperature(), 0.001f);
        }

        @Test
        @DisplayName("given no readings, when getting reading count, then count equals zero")
        void givenNoReadings_whenGettingReadingCount_thenCountEqualsZero() {
            assertEquals(0, stats.getReadingCount());
        }
    }

    @Nested
    @DisplayName("When integrated with WeatherStation")
    class IntegrationWithWeatherStation {

        @Test
        @DisplayName("given stats registered to a station, when station publishes measurements, then stats are updated")
        void givenStatsRegisteredToStation_whenStationPublishesMeasurements_thenStatsAreUpdated() {
            // Arrange
            WeatherStation station = new WeatherStation();
            station.registerObserver(stats);

            // Act
            station.setMeasurements(10.0f, 60.0f);
            station.setMeasurements(20.0f, 60.0f);

            // Assert
            assertEquals(15.0f, stats.getAverageTemperature(), 0.001f);
            assertEquals(10.0f, stats.getMinTemperature(), 0.001f);
            assertEquals(20.0f, stats.getMaxTemperature(), 0.001f);
        }
    }
}
