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

        Student vali = new Student("Vali", (byte) 21, -3);


    }
}