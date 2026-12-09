public class ElectricCar extends Vehicle {
    public ElectricCar(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void startEngine() {
        System.out.println("Starting an electric car\n");
    }
}
