package org.iis.designpatterns.observer.display;

import org.iis.designpatterns.observer.Observer;
import org.iis.designpatterns.observer.Subject;
import org.iis.designpatterns.observer.WeatherStation;

/**
 * A display that shows the current humidity reading.
 *
 * <p>This class is a concrete {@link Observer} in the Observer pattern. It registers
 * itself with a {@link Subject} (typically a {@link WeatherStation}) and prints the
 * latest humidity to the console each time the subject's state changes.
 *
 * @see Observer
 * @see Subject
 * @see WeatherStation
 * @see TemperatureDisplay
 * @see WeatherStats
 */
public class HumidityDisplay implements Observer {

  /** The last humidity value received from the subject. */
  private float humidity;

  /**
   * {@inheritDoc}
   *
   * <p>Stores the new humidity and prints it to the console.
   */
  @Override
  public void update(float temperature, float humidity) {
    this.humidity = humidity;
    display();
  }

  /**
   * Prints the current humidity reading to the console.
   */
  public void display() {
    System.out.println("Humidity display: " + humidity + " %");
  }

  /**
   * Returns the most recently received humidity value.
   *
   * @return relative humidity as a percentage (0–100)
   */
  public float getHumidity() {
    return humidity;
  }
}
