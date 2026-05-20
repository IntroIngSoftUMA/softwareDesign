package org.iis.solid.dependenceinversion.withoutdip;

/**
 * A simple light bulb implementation that demonstrates a violation of the Dependency Inversion
 * Principle.
 *
 * <p>This class represents a concrete implementation of a light bulb that can be turned on and off.
 * It's part of an example showing tight coupling between high-level and low-level modules.
 *
 * <p>This implementation has the following issues:
 *
 * <ul>
 *   <li>Direct dependency on a concrete implementation in the {@link Switch} class
 *   <li>No abstraction layer between high-level and low-level modules
 *   <li>Difficult to extend or test in isolation
 * </ul>
 *
 * @see Switch
 */
public class LightBulb {

  /**
   * Turns the light bulb on.
   *
   * <p>Prints a message to the console indicating the bulb has been turned on. In a real-world
   * scenario, this would control the actual hardware.
   */
  public void turnOn() {
    System.out.println("LightBulb: Bulb turned on");
  }

  /**
   * Turns the light bulb off.
   *
   * <p>Prints a message to the console indicating the bulb has been turned off. In a real-world
   * scenario, this would control the actual hardware.
   */
  public void turnOff() {
    System.out.println("LightBulb: Bulb turned off");
  }
}
