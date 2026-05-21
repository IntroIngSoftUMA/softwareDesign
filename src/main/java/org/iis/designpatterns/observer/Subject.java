package org.iis.designpatterns.observer;

/**
 * The Subject interface defines the contract for objects that maintain a list of
 * {@link Observer}s and notify them when their state changes.
 *
 * <p>This interface is the publisher side of the Observer pattern. A concrete subject
 * (such as {@link WeatherStation}) holds state that observers are interested in. When
 * that state changes, the subject iterates over all registered observers and calls
 * their {@link Observer#update(float, float)} method.
 *
 * @see Observer
 * @see WeatherStation
 */
public interface Subject {

  /**
   * Registers an observer so that it will be notified of future state changes.
   *
   * @param observer the observer to add; must not be {@code null}
   */
  void registerObserver(Observer observer);

  /**
   * Removes a previously registered observer. After this call the observer will no
   * longer receive notifications.
   *
   * @param observer the observer to remove; if not registered, this is a no-op
   */
  void removeObserver(Observer observer);

  /**
   * Notifies all currently registered observers of the subject's latest state by
   * calling their {@link Observer#update(float, float)} method.
   */
  void notifyObservers();
}
