public class PayPalPayment extends PaymentMethod {
    private String email;

    public PayPalPayment(String email) {
        super();
        this.email = email;
    }

    @Override
    public void processPayment(double amount) {
        if (!isValidEmail()) {
            System.out.println("Incorrect Email");
            return;
        }
        System.out.println("Payment processed: $" + amount);
        System.out.println("Transaction Fee: $" + calculateTransactionFee(amount));
    }

    @Override
    public void refundPayment(double amount) {
        if (!isValidEmail()) {
            System.out.println("Incorrect Email");
            return;
        }
        System.out.println("Refund processed: $" + amount);
    }

    @Override
    protected double calculateTransactionFee(double amount) {
        return amount / 1000;
    }

    private boolean isValidEmail() {
        return email.contains("@");
    }

}
