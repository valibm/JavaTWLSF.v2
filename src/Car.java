public class Car extends Vehicle {
    public Car(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void startEngine() {
        System.out.println("Starting a Car\n");
    }
}
