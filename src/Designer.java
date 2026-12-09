public class Designer extends Employee{
    public Designer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void calculateBonus() {
        System.out.println(super.getName() + " this designer's bonus for current month is: "
        + (super.getSalary() * 0.15) + "$\n");
    }
}
