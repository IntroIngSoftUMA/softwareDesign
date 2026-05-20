package org.iis.designpatterns.factory;

import org.iis.designpatterns.factory.vehicle.Car;
import org.iis.designpatterns.factory.vehicle.Motorcycle;
import org.iis.designpatterns.factory.vehicle.Truck;

/**
 * A factory class for creating different types of vehicles.
 *
 * <p>This class implements the Factory Method pattern, providing a way to create instances of
 * {@link Vehicle} implementations without exposing the instantiation logic to the client. It
 * encapsulates the object creation logic in a single place, making it easier to maintain and
 * extend.
 *
 * @see Vehicle
 * @see Car
 * @see Motorcycle
 * @see Truck
 */
public class VehicleFactory {

  /**
   * Creates and returns a specific type of vehicle based on the provided type string.
   *
   * <p>This method is case-insensitive and supports the following vehicle types:
   *
   * <ul>
   *   <li>"CAR" - Creates a new {@link Car} instance
   *   <li>"MOTORCYCLE" - Creates a new {@link Motorcycle} instance
   *   <li>"TRUCK" - Creates a new {@link Truck} instance
   * </ul>
   *
   * @param vehicleType A string representing the type of vehicle to create (case-insensitive)
   * @return A new instance of the specified vehicle type
   * @throws RuntimeException if the vehicleType is null or not recognized
   */
  public Vehicle createVehicle(String vehicleType) {
    if (vehicleType == null) {
      throw new RuntimeException("Vehicle type cannot be null");
    }

    Vehicle vehicle;

    if (vehicleType.equalsIgnoreCase("CAR")) {
      vehicle = new Car();
    } else if (vehicleType.equalsIgnoreCase("MOTORCYCLE")) {
      vehicle = new Motorcycle();
    } else if (vehicleType.equalsIgnoreCase("TRUCK")) {
      vehicle = new Truck();
    } else {
      throw new RuntimeException("Vehicle type unknown: " + vehicleType);
    }

    return vehicle;
  }
}
