package org.iis.designpatterns.factory;

import org.iis.designpatterns.factory.vehicle.Car;
import org.iis.designpatterns.factory.vehicle.Motorcycle;
import org.iis.designpatterns.factory.vehicle.Truck;

/**
 * The Vehicle interface represents a generic vehicle in the system.
 *
 * <p>This interface serves as the base contract for all vehicle types in the factory pattern
 * implementation. Any class implementing this interface can be created by the {@link
 * VehicleFactory}.
 *
 * @see Car
 * @see Motorcycle
 * @see Truck
 * @see VehicleFactory
 */
public interface Vehicle {

  /**
   * Drives the vehicle, performing the primary action associated with the vehicle type.
   *
   * <p>The specific behavior of this method is determined by the concrete implementation of the
   * Vehicle interface. Each vehicle type (Car, Motorcycle, Truck) will have its own implementation
   * of this method.
   *
   */
  void drive();
}
