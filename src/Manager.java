public class Manager extends Employee{
    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void calculateBonus() {
        double salary = getSalary();
        System.out.println(super.getName() + "this manager's bonus for this month is: "
        + (salary + salary * 0.25) + "$\n");
    }
}
