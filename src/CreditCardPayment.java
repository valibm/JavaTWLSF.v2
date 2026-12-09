public class CreditCardPayment  extends Payment{
    @Override
    public void pay() {
        System.out.println("Paid with a credit card");
    }
}
