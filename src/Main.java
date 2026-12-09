public class Main {
    public static void main(String[] args) {
        BankAccount valisAccount = new  BankAccount("Arno Dorian", 999);
        BankAccount alisAccount = new  BankAccount("Edward Kenway", 469);

        System.out.println("---Exercise1---");
        System.out.println("Balance before deposit:");
        valisAccount.displayBalance();
        valisAccount.deposit(345.78);
        System.out.println("Balance after deposit:");
        valisAccount.displayBalance();
        System.out.println("Balance before withdrawal:");
        alisAccount.displayBalance();
        alisAccount.withdraw(123.63);
        System.out.println("Balance after withdrawal:");
        alisAccount.displayBalance();

        Student vali = new Student("Vali", (byte) 21, 100);
        Student ali = new Student("Ali", (byte) 20, 89);
        Student bob = new Student("Bob", (byte) 22, 90);

        System.out.println("---Exercise2---");
        displayStudentBehavior(vali);
        displayStudentBehavior(ali);
        displayStudentBehavior(bob);

        Cat mestan = new Cat("Mestan");
        Dog rex = new Dog("Rex");
        Bird tony = new Bird("Tony");

        System.out.println("---Exercise3---");
        displayAnimalBehavior(mestan);
        displayAnimalBehavior(rex);
        displayAnimalBehavior(tony);

        Teacher teacher = new Teacher("Vali", (byte) 35, "Physics");
        Student2 student = new Student2("Ali", (byte) 21, 1);

        System.out.println("---Exercise4---");
        displayPersonBehaviour(teacher);
        displayPersonBehaviour(student);

        Shape circle = new Circle(8);
        Shape rectangle = new Rectangle(5, 4);
        Shape triangle = new Triangle(7,6);

        System.out.println("---Exercise5---");
        displayShapeBehaviour(circle);
        displayShapeBehaviour(rectangle);
        displayShapeBehaviour(triangle);

        Employee manager = new Manager("Johnathan", 3700);
        Employee developer = new Developer("Lucy", 2900);
        Employee designer = new Designer("Edmund", 2500);

        System.out.println("---Exercise6---");
        displayEmployeeBehaviour(manager);
        displayEmployeeBehaviour(developer);
        displayEmployeeBehaviour(designer);

        Payment creditCardPayment = new CreditCardPayment();
        Payment cashPayment = new CashPayment();
        Payment payPalPayment = new PayPalPayment();

        System.out.println("---Exercise7---");
        creditCardPayment.pay();
        cashPayment.pay();
        payPalPayment.pay();

        Vehicle car = new Car("Mercedes", "GLS");
        Vehicle motorcycle = new Motorcycle("Yamaha", "YZF");
        Vehicle electricCar = new ElectricCar("Tesla", "Model S");

        System.out.println("---Exercise8---");
        Garage.serviceVehicle(car);
        Garage.serviceVehicle(motorcycle);
        Garage.serviceVehicle(electricCar);
    }

    public static void displayStudentBehavior (Student student) {
        student.study();
        student.introduce();
        student.displayGrade();
        System.out.println();
    }

    public static void displayAnimalBehavior(Animal animal) {
        animal.makeSound();
        animal.eat();
        animal.sleep();
        System.out.println();
    }

    public static void displayPersonBehaviour(Student2 student) {
        student.introduce();
        student.study();
        System.out.println();
    }

    public static void displayPersonBehaviour(Teacher teacher) {
        teacher.introduce();
        teacher.teach();
        System.out.println();
    }

    public static void displayShapeBehaviour(Shape shape) {
        System.out.println("The size of the area of this object is: " + shape.calculateArea() + "\n");
    }

    public static void displayEmployeeBehaviour(Employee employee) {
        employee.displayInfo();
        employee.calculateBonus();
    }
}