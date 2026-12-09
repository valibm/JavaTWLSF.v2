public class Garage {
    public static void serviceVehicle(Vehicle vehicle) {
        vehicle.displayInfo();
        vehicle.startEngine();

        System.out.println(vehicle.getBrand() + vehicle.getModel()
        + " is under repair.\n");
    }
}
