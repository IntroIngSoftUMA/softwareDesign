package org.iis.designpatterns.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * A weather station that acts as the concrete {@link Subject} in the Observer pattern.
 *
 * <p>The station holds the current temperature and humidity readings. Whenever those
 * measurements are updated via {@link #setMeasurements(float, float)}, it automatically
 * notifies all registered {@link Observer}s with the new values.
 *
 * <p>Observers can subscribe and unsubscribe at any time through
 * {@link #registerObserver(Observer)} and {@link #removeObserver(Observer)}.
 *
 * @see Subject
 * @see Observer
 */
public class WeatherStation implements Subject {

  /** List of currently registered observers. */
  private final List<Observer> observers;

  /** Most recent temperature reading, in degrees Celsius. */
  private float temperature;

  /** Most recent relative humidity reading, as a percentage (0–100). */
  private float humidity;

  /**
   * Creates a new {@code WeatherStation} with no registered observers and zeroed
   * initial measurements.
   */
  public WeatherStation() {
    this.observers = new ArrayList<>();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void registerObserver(Observer observer) {
    observers.add(observer);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeObserver(Observer observer) {
    observers.remove(observer);
  }

  /**
   * {@inheritDoc}
   *
   * <p>Each observer receives the current {@link #temperature} and {@link #humidity}
   * values at the moment this method is called.
   */
  @Override
  public void notifyObservers() {
    for (Observer observer : observers) {
      observer.update(temperature, humidity);
    }
  }

  /**
   * Updates the weather measurements and immediately notifies all registered observers.
   *
   * @param temperature the new temperature reading, in degrees Celsius
   * @param humidity    the new relative humidity reading, as a percentage (0–100)
   */
  public void setMeasurements(float temperature, float humidity) {
    this.temperature = temperature;
    this.humidity = humidity;
    notifyObservers();
  }

  /**
   * Returns the most recent temperature reading.
   *
   * @return temperature in degrees Celsius
   */
  public float getTemperature() {
    return temperature;
  }

  /**
   * Returns the most recent humidity reading.
   *
   * @return relative humidity as a percentage (0–100)
   */
  public float getHumidity() {
    return humidity;
  }
}
