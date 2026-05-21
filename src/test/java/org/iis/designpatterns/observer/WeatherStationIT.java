package org.iis.designpatterns.observer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

/**
 * Top-down integration tests for {@link WeatherStation}.
 *
 * <p>These tests treat {@link WeatherStation} as the system under test and replace
 * every {@link Observer} with a mock object. This isolates the subject's notification
 * logic from any concrete observer implementation, following the top-down integration
 * testing strategy:
 *
 * <ol>
 *   <li>Start at the highest-level component ({@link WeatherStation}).</li>
 *   <li>Stub or mock all direct collaborators ({@link Observer}).</li>
 *   <li>Verify that the subject interacts with its collaborators as expected.</li>
 * </ol>
 *
 * <p>Assertions use Mockito's {@code verify()} to check <em>interactions</em> rather
 * than state — a key distinction from plain unit tests.
 *
 * @see WeatherStation
 * @see Observer
 */
@DisplayName("Top-down integration tests for WeatherStation")
class WeatherStationIT {

    private WeatherStation station;
    private Observer mockObserver;

    @BeforeEach
    void setUp() {
        station = new WeatherStation();
        mockObserver = mock(Observer.class);
    }

    @Nested
    @DisplayName("When notifying registered observers")
    class NotifyRegisteredObservers {

        @Test
        @DisplayName("given one registered observer, when measurements are set, then update is called once with correct values")
        void givenOneRegisteredObserver_whenMeasurementsAreSet_thenUpdateIsCalledOnceWithCorrectValues() {
            // Arrange
            station.registerObserver(mockObserver);

            // Act
            station.setMeasurements(22.5f, 65.0f);

            // Assert — verify the subject called update() with the exact values
            verify(mockObserver).update(22.5f, 65.0f);
        }

        @Test
        @DisplayName("given two registered observers, when measurements are set, then both observers receive the update")
        void givenTwoRegisteredObservers_whenMeasurementsAreSet_thenBothObserversReceiveTheUpdate() {
            // Arrange
            Observer anotherMock = mock(Observer.class);
            station.registerObserver(mockObserver);
            station.registerObserver(anotherMock);

            // Act
            station.setMeasurements(18.0f, 70.0f);

            // Assert
            verify(mockObserver).update(18.0f, 70.0f);
            verify(anotherMock).update(18.0f, 70.0f);
        }

        @Test
        @DisplayName("given two measurements published, when observer is registered before both, then update is called twice")
        void givenTwoMeasurementsPublished_whenObserverRegisteredBeforeBoth_thenUpdateIsCalledTwice() {
            // Arrange
            station.registerObserver(mockObserver);

            // Act
            station.setMeasurements(10.0f, 50.0f);
            station.setMeasurements(20.0f, 60.0f);

            // Assert
            verify(mockObserver, times(2)).update(org.mockito.ArgumentMatchers.anyFloat(),
                    org.mockito.ArgumentMatchers.anyFloat());
        }
    }

    @Nested
    @DisplayName("When an observer is removed")
    class RemovedObserver {

        @Test
        @DisplayName("given a removed observer, when measurements are set, then update is never called")
        void givenRemovedObserver_whenMeasurementsAreSet_thenUpdateIsNeverCalled() {
            // Arrange
            station.registerObserver(mockObserver);
            station.removeObserver(mockObserver);

            // Act
            station.setMeasurements(25.0f, 55.0f);

            // Assert — the removed observer must not receive any notification
            verify(mockObserver, never()).update(org.mockito.ArgumentMatchers.anyFloat(),
                    org.mockito.ArgumentMatchers.anyFloat());
        }

        @Test
        @DisplayName("given observer registered between two measurements, when second measurement set, then update is called once")
        void givenObserverRegisteredBetweenTwoMeasurements_whenSecondMeasurementSet_thenUpdateIsCalledOnce() {
            // Arrange — first measurement published before the observer subscribes
            station.setMeasurements(10.0f, 50.0f);
            station.registerObserver(mockObserver);

            // Act
            station.setMeasurements(20.0f, 60.0f);

            // Assert — observer only receives the second measurement
            verify(mockObserver, times(1)).update(20.0f, 60.0f);
        }
    }
}
