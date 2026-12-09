public class Manager extends Employee{
    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void calculateBonus() {
        System.out.println(super.getName() + "this manager's bonus for this month is: "
        + (super.getSalary() * 0.25) + "$\n");
    }
}
