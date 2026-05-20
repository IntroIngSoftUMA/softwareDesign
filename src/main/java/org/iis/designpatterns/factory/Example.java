package org.iis.designpatterns.factory;

public class Example {
  public static void main(String[] args) {
    VehicleFactory factory = new VehicleFactory();

    // Create a car
    Vehicle car = factory.createVehicle("CAR");
    car.drive(); // Output: Driving a car

    // Create a motorcycle
    Vehicle motorcycle = factory.createVehicle("MOTORCYCLE");
    motorcycle.drive(); // Output: Riding a motorcycle

    // Create a truck
    Vehicle truck = factory.createVehicle("TRUCK");
    truck.drive(); // Output: Driving a truck
  }
}
