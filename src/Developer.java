public class Developer extends Employee{
    public Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void calculateBonus() {
        double salary = this.getSalary();
        System.out.println(super.getName() + " this developer's bonus for current month is: "
        + (salary + salary * 0.2) + "$\n");
    }
}
