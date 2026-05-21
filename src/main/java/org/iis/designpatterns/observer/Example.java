package org.iis.designpatterns.observer;

import org.iis.designpatterns.observer.display.HumidityDisplay;
import org.iis.designpatterns.observer.display.TemperatureDisplay;
import org.iis.designpatterns.observer.display.WeatherStats;

/**
 * Demonstrates the Observer pattern using a weather station scenario.
 *
 * <p>A {@link WeatherStation} acts as the subject. Three observers subscribe to it:
 * a {@link TemperatureDisplay}, a {@link HumidityDisplay}, and a {@link WeatherStats}.
 * Each time the station receives new measurements, all registered observers are
 * notified automatically. The example also shows how an observer can unsubscribe and
 * stop receiving updates.
 */
public class Example {

  /**
   * Entry point for the Observer pattern demonstration.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    WeatherStation station = new WeatherStation();

    TemperatureDisplay tempDisplay = new TemperatureDisplay();
    HumidityDisplay humDisplay = new HumidityDisplay();
    WeatherStats stats = new WeatherStats();

    // Register all three observers
    station.registerObserver(tempDisplay);
    station.registerObserver(humDisplay);
    station.registerObserver(stats);

    System.out.println("--- First measurement ---");
    station.setMeasurements(22.5f, 65.0f);
    // All three observers receive the update

    System.out.println("\n--- Second measurement ---");
    station.setMeasurements(18.0f, 70.0f);

    // Unsubscribe the humidity display
    station.removeObserver(humDisplay);

    System.out.println("\n--- Third measurement (humidity display unsubscribed) ---");
    station.setMeasurements(25.0f, 55.0f);
    // Only tempDisplay and stats receive this update
  }
}
