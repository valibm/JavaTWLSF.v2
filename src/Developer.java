public class Developer extends Employee{
    public Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void calculateBonus() {
        System.out.println(super.getName() + " this developer's bonus for current month is: "
        + (super.getSalary() * 0.2) + "$\n");
    }
}
