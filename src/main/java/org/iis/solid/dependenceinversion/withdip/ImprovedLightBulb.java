package org.iis.solid.dependenceinversion.withdip;

/**
 * An improved implementation of a light bulb that follows the Dependency Inversion Principle.
 *
 * <p>This class implements the {@link Switchable} interface, allowing it to be controlled by the
 * {@link ImprovedSwitch} class. It demonstrates how to properly implement a low-level module that
 * adheres to DIP by depending on abstractions rather than concrete implementations.
 *
 * <p>Key improvements over the original implementation:
 *
 * <ul>
 *   <li>Implements the {@code Switchable} interface
 *   <li>Can be easily replaced with any other {@code Switchable} implementation
 *   <li>Follows the Open/Closed Principle - can be extended without modifying existing code
 * </ul>
 *
 * @see Switchable
 * @see ImprovedSwitch
 */
public class ImprovedLightBulb implements Switchable {

  /**
   * Turns the light bulb on.
   *
   * <p>Prints a message to the console indicating the bulb has been turned on. In a real-world
   * scenario, this would control the actual hardware.
   */
  @Override
  public void turnOn() {
    System.out.println("ImprovedLightBulb: Bulb turned on");
  }

  /**
   * Turns the light bulb off.
   *
   * <p>Prints a message to the console indicating the bulb has been turned off. In a real-world
   * scenario, this would control the actual hardware.
   */
  @Override
  public void turnOff() {
    System.out.println("ImprovedLightBulb: Bulb turned off");
  }
}
