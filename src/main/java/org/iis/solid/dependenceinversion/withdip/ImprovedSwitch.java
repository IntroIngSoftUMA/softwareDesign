package org.iis.solid.dependenceinversion.withdip;

/**
 * An improved switch implementation that follows the Dependency Inversion Principle.
 *
 * <p>This class demonstrates how to properly implement a high-level module that depends on
 * abstractions rather than concrete implementations. It can work with any device that implements
 * the {@link Switchable} interface, making it more flexible and maintainable.
 *
 * <p>Key improvements over the original implementation:
 * <ul>
 *   <li>Depends on the {@code Switchable} interface, not concrete implementations
 *   <li>Uses constructor injection for dependency injection
 *   <li>Can work with any {@code Switchable} implementation without modification
 *   <li>Follows the Open/Closed Principle
 * </ul>
 *
 * @see Switchable
 * @see ImprovedLightBulb
 * @see Fan
 */
public class ImprovedSwitch {
    private final Switchable device;

    /**
     * Creates a new switch that controls the specified {@code Switchable} device.
     *
     * @param device The device to be controlled by this switch. Must not be null.
     * @throws IllegalArgumentException if the device parameter is null
     */
    public ImprovedSwitch(Switchable device) {
        if (device == null) {
            throw new IllegalArgumentException("Device cannot be null");
        }
        this.device = device;
    }

    /**
     * Operates the switch, randomly turning the connected device on or off.
     *
     * <p>This method demonstrates the switch's operation by randomly deciding whether to turn
     * the device on or off. It works with any {@code Switchable} implementation.
     *
     * <p>Note: Using {@code Math.random()} is for demonstration purposes only. In a real application,
     * the switch state would typically be determined by user input or another control mechanism.
     */
    public void operate() {
        // Some logic to determine on or off
        boolean turnOn = Math.random() > 0.5;

        if (turnOn) {
            device.turnOn();
        } else {
            device.turnOff();
        }
    }
}
