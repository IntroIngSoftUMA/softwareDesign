package org.iis.solid.dependenceinversion.withdip;

/**
 * A fan implementation that demonstrates the Dependency Inversion Principle.
 *
 * <p>This class implements the {@link Switchable} interface, representing a fan that can be turned
 * on and off. It serves as an example of how multiple device types can implement the same interface
 * and be used interchangeably by the {@link ImprovedSwitch} class.
 *
 * <p>Key features:
 *
 * <ul>
 *   <li>Implements the {@code Switchable} interface
 *   <li>Can be used with any {@code ImprovedSwitch} without modification
 *   <li>Demonstrates the flexibility of programming to an interface
 *   <li>Follows the Open/Closed Principle
 * </ul>
 *
 * @see Switchable
 * @see ImprovedSwitch
 */
public class Fan implements Switchable {

  /**
   * Turns the fan on, starting its rotation.
   *
   * <p>Prints a message to the console indicating the fan has started rotating. In a real-world
   * scenario, this would activate the fan's motor.
   */
  @Override
  public void turnOn() {
    System.out.println("Fan: Started rotating");
  }

  /**
   * Turns the fan off, stopping its rotation.
   *
   * <p>Prints a message to the console indicating the fan has stopped rotating. In a real-world
   * scenario, this would deactivate the fan's motor.
   */
  @Override
  public void turnOff() {
    System.out.println("Fan: Stopped rotating");
  }
}
