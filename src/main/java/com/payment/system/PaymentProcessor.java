package com.payment.system;

public class PaymentProcessor {
    public boolean processPayment(double amount, String cardNumber, String cvv) {
    // This returns the result of the logic directly
    return amount > 0 && 
           cardNumber != null && cardNumber.length() == 16 && 
           cvv != null && cvv.length() == 3;
}

}
