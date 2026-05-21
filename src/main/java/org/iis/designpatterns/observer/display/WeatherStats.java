package org.iis.designpatterns.observer.display;

import org.iis.designpatterns.observer.Observer;
import org.iis.designpatterns.observer.Subject;
import org.iis.designpatterns.observer.WeatherStation;

/**
 * A statistical display that tracks temperature over time and shows the average,
 * minimum and maximum values received so far.
 *
 * <p>This class is a concrete {@link Observer} in the Observer pattern. Unlike
 * {@link TemperatureDisplay} or {@link HumidityDisplay}, it accumulates state across
 * multiple notifications, illustrating that observers can process data rather than
 * merely relay it.
 *
 * @see Observer
 * @see Subject
 * @see WeatherStation
 * @see TemperatureDisplay
 * @see HumidityDisplay
 */
public class WeatherStats implements Observer {

  /** Sum of all temperature readings received, used to compute the average. */
  private float temperatureSum;

  /** Minimum temperature seen across all readings. */
  private float minTemperature;

  /** Maximum temperature seen across all readings. */
  private float maxTemperature;

  /** Total number of readings received. */
  private int readingCount;

  /**
   * Creates a new {@code WeatherStats} with no readings recorded yet.
   */
  public WeatherStats() {
    this.temperatureSum = 0f;
    this.minTemperature = Float.MAX_VALUE;
    this.maxTemperature = Float.MIN_VALUE;
    this.readingCount = 0;
  }

  /**
   * {@inheritDoc}
   *
   * <p>Accumulates the temperature value and prints the updated statistics.
   */
  @Override
  public void update(float temperature, float humidity) {
    temperatureSum += temperature;
    readingCount++;

    if (temperature < minTemperature) {
      minTemperature = temperature;
    }
    if (temperature > maxTemperature) {
      maxTemperature = temperature;
    }
    display();
  }

  /**
   * Prints the accumulated temperature statistics (average, min and max) to the console.
   */
  public void display() {
    System.out.println(
        "Weather stats — avg: " + getAverageTemperature()
        + " °C, min: " + minTemperature
        + " °C, max: " + maxTemperature + " °C");
  }

  /**
   * Returns the average temperature across all readings received so far.
   *
   * @return average temperature in degrees Celsius, or {@code 0} if no readings exist
   */
  public float getAverageTemperature() {
    return readingCount == 0 ? 0f : temperatureSum / readingCount;
  }

  /**
   * Returns the minimum temperature seen across all readings.
   *
   * @return minimum temperature in degrees Celsius
   */
  public float getMinTemperature() {
    return minTemperature;
  }

  /**
   * Returns the maximum temperature seen across all readings.
   *
   * @return maximum temperature in degrees Celsius
   */
  public float getMaxTemperature() {
    return maxTemperature;
  }

  /**
   * Returns the total number of readings received so far.
   *
   * @return number of {@link #update(float, float)} calls received
   */
  public int getReadingCount() {
    return readingCount;
  }
}
