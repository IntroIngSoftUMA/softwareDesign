package org.iis.solid.dependenceinversion.withoutdip;

/**
 * A switch implementation that demonstrates a violation of the Dependency Inversion Principle (DIP).
 *
 * <p>This class represents a switch that controls a light bulb. It directly depends on the concrete
 * {@link LightBulb} class, which violates the Dependency Inversion Principle. This creates tight
 * coupling between the high-level {@code Switch} class and the low-level {@code LightBulb} class.
 *
 * <p>Issues with this implementation:
 * <ul>
 *   <li>Direct instantiation of {@code LightBulb} in the constructor</li>
 *   <li>Cannot be reused with other types of devices</li>
 *   <li>Difficult to test in isolation (requires actual {@code LightBulb})</li>
 *   <li>Violates the Open/Closed Principle - requires modification to support new device types</li>
 * </ul>
 *
 * @see LightBulb
 */
public class Switch {
    private final LightBulb bulb;

    /**
     * Creates a new Switch instance with a default LightBulb.
     *
     * <p>This constructor directly instantiates a {@link LightBulb}, creating a tight coupling
     * between the Switch and LightBulb classes. This makes the code less flexible and harder to
     * maintain or extend.
     */
    public Switch() {
        // Direct dependency on a low-level module (violates DIP)
        this.bulb = new LightBulb();
    }

    /**
     * Operates the switch, randomly turning the connected light bulb on or off.
     *
     * <p>This method demonstrates the switch's operation by randomly deciding whether to turn
     * the light bulb on or off. It directly calls methods on the concrete {@code LightBulb} instance.
     *
     * <p>Note: Using {@code Math.random()} is for demonstration purposes only. In a real application,
     * the switch state would be determined by user input or another control mechanism.
     */
    public void operate() {
        // Some logic to determine on or off
        boolean turnOn = Math.random() > 0.5;

        if (turnOn) {
            bulb.turnOn();
        } else {
            bulb.turnOff();
        }
    }
}
