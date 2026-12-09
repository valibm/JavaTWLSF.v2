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
        System.out.println();
        displayStudentBehavior(ali);
        System.out.println();
        displayStudentBehavior(bob);
    }

    public static void displayStudentBehavior (Student student) {
        student.study();
        student.introduce();
        student.displayGrade();
    }
}