public class main {

    public static void main(String[] args) {
        PaymentMethod[] methods = new PaymentMethod[2];
        CreditCardPayment creditCardPayment = new CreditCardPayment(123456789, 123);
        methods[0] = creditCardPayment;
        methods[1] = new PayPalPayment("testing@gmail.com");

        (methods[0]).processPayment(100);
        (methods[1]).refundPayment(500);
    }

}
