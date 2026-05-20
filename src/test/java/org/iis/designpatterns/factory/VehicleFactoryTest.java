package org.iis.designpatterns.factory;

import org.iis.designpatterns.factory.vehicle.Car;
import org.iis.designpatterns.factory.vehicle.Motorcycle;
import org.iis.designpatterns.factory.vehicle.Truck;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Unit tests for class VehicleFactory")
class VehicleFactoryTest {

    private VehicleFactory factory;

    @BeforeEach
    void setUp() {
        factory = new VehicleFactory();
    }

    @Nested
    @DisplayName("When creating a vehicle with a valid type")
    class CreateVehicleWithValidType {

        @Test
        @DisplayName("given type CAR, when creating vehicle, then a Car instance is returned")
        void givenTypeCAR_whenCreatingVehicle_thenCarInstanceIsReturned() {
            // Arrange
            String vehicleType = "CAR";

            // Act
            Vehicle result = factory.createVehicle(vehicleType);

            // Assert
            assertInstanceOf(Car.class, result);
        }

        @Test
        @DisplayName("given type MOTORCYCLE, when creating vehicle, then a Motorcycle instance is returned")
        void givenTypeMOTORCYCLE_whenCreatingVehicle_thenMotorcycleInstanceIsReturned() {
            // Arrange
            String vehicleType = "MOTORCYCLE";

            // Act
            Vehicle result = factory.createVehicle(vehicleType);

            // Assert
            assertInstanceOf(Motorcycle.class, result);
        }

        @Test
        @DisplayName("given type TRUCK, when creating vehicle, then a Truck instance is returned")
        void givenTypeTRUCK_whenCreatingVehicle_thenTruckInstanceIsReturned() {
            // Arrange
            String vehicleType = "TRUCK";

            // Act
            Vehicle result = factory.createVehicle(vehicleType);

            // Assert
            assertInstanceOf(Truck.class, result);
        }
    }

    @Nested
    @DisplayName("When creating a vehicle with case variations")
    class CreateVehicleWithCaseVariations {

        @Test
        @DisplayName("given lowercase type car, when creating vehicle, then a Car instance is returned")
        void givenLowercaseTypeCar_whenCreatingVehicle_thenCarInstanceIsReturned() {
            // Arrange
            String vehicleType = "car";

            // Act
            Vehicle result = factory.createVehicle(vehicleType);

            // Assert
            assertInstanceOf(Car.class, result);
        }

        @Test
        @DisplayName("given mixed case type Car, when creating vehicle, then a Car instance is returned")
        void givenMixedCaseTypeCar_whenCreatingVehicle_thenCarInstanceIsReturned() {
            // Arrange
            String vehicleType = "Car";

            // Act
            Vehicle result = factory.createVehicle(vehicleType);

            // Assert
            assertInstanceOf(Car.class, result);
        }
    }

    @Nested
    @DisplayName("When creating a vehicle with an invalid type")
    class CreateVehicleWithInvalidType {

        @Test
        @DisplayName("given null type, when creating vehicle, then RuntimeException is thrown")
        void givenNullType_whenCreatingVehicle_thenRuntimeExceptionIsThrown() {
            // Arrange
            Executable executable = () -> factory.createVehicle(null);

            // Act & Assert
            assertThrows(RuntimeException.class, executable);
        }

        @Test
        @DisplayName("given unknown type BUS, when creating vehicle, then RuntimeException is thrown")
        void givenUnknownTypeBUS_whenCreatingVehicle_thenRuntimeExceptionIsThrown() {
            // Arrange
            Executable executable = () -> factory.createVehicle("BUS");

            // Act & Assert
            assertThrows(RuntimeException.class, executable);
        }
    }
}
