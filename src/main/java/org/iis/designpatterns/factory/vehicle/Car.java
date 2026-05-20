package org.iis.designpatterns.factory.vehicle;

import org.iis.designpatterns.factory.Vehicle;
import org.iis.designpatterns.factory.VehicleFactory;

/**
 * Represents a car as a type of vehicle in the system.
 *
 * <p>This class implements the {@link Vehicle} interface and provides the specific behavior for a
 * car. It's one of the concrete products that can be created by the {@link VehicleFactory}.
 *
 * @see Vehicle
 * @see VehicleFactory
 */
public class Car implements Vehicle {

  /**
   * Drives the car, printing a message to the console.
   *
   * <p>This method implements the abstract method from the {@link Vehicle} interface. When called,
   * it will output "Driving a car" to indicate the car is in motion.
   */
  @Override
  public void drive() {
    System.out.println("Driving a car");
  }
}
