public class Main {
    public static void main(String[] args) {
        BankAccount valisAccount = new  BankAccount("Vali Mustafayev", 999);
        BankAccount alisAccount = new  BankAccount("Ali Aliyev", 469);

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
}