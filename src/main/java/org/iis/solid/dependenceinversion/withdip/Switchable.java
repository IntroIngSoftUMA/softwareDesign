package org.iis.solid.dependenceinversion.withdip;

/**
 * An interface that defines the contract for switchable devices.
 *
 * <p>This interface represents the abstraction that both high-level and low-level modules depend
 * on, following the Dependency Inversion Principle. It allows the {@link ImprovedSwitch} to work
 * with any device that implements this interface without knowing the concrete implementation.
 *
 * <p>Implementing classes should provide specific behavior for turning the device on and off.
 *
 * @see ImprovedSwitch
 * @see ImprovedLightBulb
 * @see Fan
 */
public interface Switchable {

  /**
   * Turns the device on.
   *
   * <p>Implementations should include the specific logic needed to activate the device.
   */
  void turnOn();

  /**
   * Turns the device off.
   *
   * <p>Implementations should include the specific logic needed to deactivate the device.
   */
  void turnOff();
}
