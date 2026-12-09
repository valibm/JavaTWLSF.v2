public class Motorcycle extends Vehicle{
    public Motorcycle(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void startEngine() {
        System.out.println("Starting a Motorcycle\n");
    }
}
