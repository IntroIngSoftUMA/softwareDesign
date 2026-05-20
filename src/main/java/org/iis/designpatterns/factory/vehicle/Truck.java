package org.iis.designpatterns.factory.vehicle;

import org.iis.designpatterns.factory.Vehicle;
import org.iis.designpatterns.factory.VehicleFactory;

/**
 * Represents a truck as a type of vehicle in the system.
 *
 * <p>This class implements the {@link Vehicle} interface and provides the specific behavior for a
 * truck. It's one of the concrete products that can be created by the {@link VehicleFactory}.
 *
 * @see Vehicle
 * @see VehicleFactory
 */
public class Truck implements Vehicle {

  /**
   * Drives the truck, printing a message to the console.
   *
   * <p>This method implements the abstract method from the {@link Vehicle} interface. When called,
   * it will output "Driving a truck" to indicate the truck is in motion.
   *
   */
  @Override
  public void drive() {
    System.out.println("Driving a truck");
  }
}
