// You're building a payment processing system for an e-commerce platform. The system needs 
// to support multiple payment methods: Credit Card, PayPal, and Bank Transfer. 

// Each payment method has:
// - A way to process a payment
// - A way to refund a payment
// - A transaction fee calculation (different for each method)

// Additionally:
// - Credit Card payments require validation of card number and CVV
// - PayPal payments require an email address
// - Bank Transfer payments require an account number and routing number

// REQUIREMENTS:
// -------------
// 1. Design an abstract class or interface structure for this payment system
// 2. Implement at least TWO concrete payment method classes
// 3. Demonstrate polymorphism by showing how different payment methods can be used 
//    interchangeably
// 4. Include proper encapsulation and validation where appropriate

// QUESTIONS FOR CANDIDATE:
// ------------------------
// 1. Would you use an abstract class or an interface for the base payment type? Why?
// 2. How would you structure the class hierarchy?
// 3. Write the code for your design (abstract class/interface + at least 2 concrete classes)
// 4. Write a simple main method that demonstrates polymorphism with your classes

// TIME ALLOCATION:
// - 5 minutes: Discuss approach and answer conceptual questions
// - 15 minutes: Code the solution
// - 5 minutes: Review and discuss design choices

public abstract class PaymentMethod {
    protected double transactionFee;
    protected double amount;
    protected double ID;

    public PaymentMethod() {
        ID = generateTransactionID();
    }

    private double generateTransactionID() {
        return System.currentTimeMillis();
    }

    // these functions are counted as virtual functions
    protected abstract void processPayment(double amount);

    protected abstract void refundPayment(double amount);

    protected abstract double calculateTransactionFee(double amount);

}
