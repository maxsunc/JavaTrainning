public class CreditCardPayment extends PaymentMethod {
    private int cardNumber;
    private int cvv;

    public CreditCardPayment(int cardNumber, int cvv) {
        super();
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public void processPayment(double amount) {

        // valdate information before anything
        if (!isValidCard()) {

            System.out.println("Incorrect CVV or Card Number");
            return;
        }

        System.out.println("Payment processed: $" + amount);
    }

    @Override
    public void refundPayment(double amount) {
        if (!isValidCard()) {
            System.out.println("Incorrect CVV or Card Number");
            return;
        }
        System.out.println("Refunded amount: " + amount);

    }

    @Override
    public double calculateTransactionFee(double amount) {
        return amount / 100;
    }

    private boolean isValidCard() {
        // checks if the card is valid
        return (String.valueOf(cardNumber).length() >= 16) && String.valueOf(cvv).length() >= 3;
    }

}