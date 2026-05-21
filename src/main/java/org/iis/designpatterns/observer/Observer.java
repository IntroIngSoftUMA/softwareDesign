package org.iis.designpatterns.observer;

import org.iis.designpatterns.observer.display.HumidityDisplay;
import org.iis.designpatterns.observer.display.TemperatureDisplay;
import org.iis.designpatterns.observer.display.WeatherStats;

/**
 * The Observer interface defines the contract for objects that want to be notified
 * of changes in a {@link Subject}.
 *
 * <p>This interface is the core of the Observer pattern. Any class that wants to
 * receive weather updates from a {@link Subject} must implement this interface.
 * When the subject's state changes, it calls {@link #update(float, float)} on all
 * registered observers.
 *
 * @see Subject
 * @see WeatherStation
 * @see TemperatureDisplay
 * @see HumidityDisplay
 * @see WeatherStats
 */
public interface Observer {

  /**
   * Called by the subject when its state changes, providing the latest measurements.
   *
   * @param temperature the current temperature reading, in degrees Celsius
   * @param humidity    the current relative humidity reading, as a percentage (0–100)
   */
  void update(float temperature, float humidity);
}
