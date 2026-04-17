package com.payment;

public class PaymentService {

    public static boolean processPayment(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (amount > 10000) {
            return false; // limit check
        }
        return true;
    }

    public static void main(String[] args) {
        double amount = 5000;

        if (processPayment(amount)) {
            System.out.println("Payment Successful");
        } else {
            System.out.println("Payment Failed");
        }
    }
}