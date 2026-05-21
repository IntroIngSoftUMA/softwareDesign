package org.iis.designpatterns.observer.display;

import org.iis.designpatterns.observer.Observer;
import org.iis.designpatterns.observer.Subject;
import org.iis.designpatterns.observer.WeatherStation;

/**
 * A display that shows the current temperature reading.
 *
 * <p>This class is a concrete {@link Observer} in the Observer pattern. It registers
 * itself with a {@link Subject} (typically a {@link WeatherStation}) and prints the
 * latest temperature to the console each time the subject's state changes.
 *
 * @see Observer
 * @see Subject
 * @see WeatherStation
 * @see HumidityDisplay
 * @see WeatherStats
 */
public class TemperatureDisplay implements Observer {

  /** The last temperature value received from the subject. */
  private float temperature;

  /**
   * {@inheritDoc}
   *
   * <p>Stores the new temperature and prints it to the console.
   */
  @Override
  public void update(float temperature, float humidity) {
    this.temperature = temperature;
    display();
  }

  /**
   * Prints the current temperature reading to the console.
   */
  public void display() {
    System.out.println("Temperature display: " + temperature + " °C");
  }

  /**
   * Returns the most recently received temperature value.
   *
   * @return temperature in degrees Celsius
   */
  public float getTemperature() {
    return temperature;
  }
}
