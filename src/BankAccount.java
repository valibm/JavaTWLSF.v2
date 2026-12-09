public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void deposit (double amount) {
        this.balance += amount;
    }

    public void withdraw (double amount) {
        if (amount < 0) {
            System.out.println("Cannot withdraw negative amount !!");
        } else if (amount > this.balance) {
            System.out.println("Insufficient funds !!");
        } else {
            this.balance -= amount;
        }
    }

    public void displayBalance () {
        System.out.println(this.owner + "'s Balance: " + this.balance + "\n");
    }
}
