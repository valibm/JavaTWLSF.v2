public class PayPalPayment extends Payment {
    @Override
    public void pay() {
        System.out.println("Paid with PayPal.");
    }
}
