import java.util.*;


interface PaymentProvider {
    boolean charge(double amount);
    boolean refund(double amount);
    String getName();
}

// Stripe
class StripePayment implements PaymentProvider {

    public boolean charge(double amount) {
        System.out.println("Stripe charged $" + amount);
        return true;
    }

    public boolean refund(double amount) {
        System.out.println("Stripe refunded $" + amount);
        return true;
    }

    public String getName() {
        return "Stripe";
    }
}

// PayPal
class PayPalPayment implements PaymentProvider {

    public boolean charge(double amount) {
        System.out.println("PayPal charged $" + amount);
        return true;
    }

    public boolean refund(double amount) {
        System.out.println("PayPal refunded $" + amount);
        return true;
    }

    public String getName() {
        return "PayPal";
    }
}

// Store Credit
class StoreCreditPayment implements PaymentProvider {

    public boolean charge(double amount) {
        System.out.println("Store Credit deducted $" + amount);
        return true;
    }

    public boolean refund(double amount) {
        System.out.println("Store Credit refunded $" + amount);
        return true;
    }

    public String getName() {
        return "Store Credit";
    }
}

// Fraud Check Interface
interface FraudCheck {
    boolean check();
}

// EU Fraud Check
class EUFraudCheck implements FraudCheck {

    public boolean check() {
        System.out.println("EU Fraud Check Passed");
        System.out.println("3D Secure Verification Passed");
        return true;
    }
}

// Payment Leg
class PaymentLeg {

    private PaymentProvider provider;
    private double amount;

    public PaymentLeg(PaymentProvider provider, double amount) {
        this.provider = provider;
        this.amount = amount;
    }

    public PaymentProvider getProvider() {
        return provider;
    }

    public double getAmount() {
        return amount;
    }
}

// Payment Service
class PaymentService {

    private FraudCheck fraudCheck;

    public PaymentService(FraudCheck fraudCheck) {
        this.fraudCheck = fraudCheck;
    }

    public void checkout(List<PaymentLeg> legs) {

        if (!fraudCheck.check()) {
            System.out.println("Fraud Detected");
            return;
        }

        List<PaymentLeg> successfulPayments = new ArrayList<>();

        for (PaymentLeg leg : legs) {

            boolean success = leg.getProvider().charge(leg.getAmount());

            if (success) {
                successfulPayments.add(leg);
            } else {

                System.out.println("Payment Failed");
                System.out.println("Rolling Back...");

                for (PaymentLeg payment : successfulPayments) {
                    payment.getProvider().refund(payment.getAmount());
                }

                return;
            }
        }

        System.out.println("Checkout Successful");
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        FraudCheck fraud = new EUFraudCheck();

        PaymentService service = new PaymentService(fraud);

        List<PaymentLeg> payments = new ArrayList<>();

        payments.add(new PaymentLeg(new StoreCreditPayment(), 30));

        payments.add(new PaymentLeg(new StripePayment(), 70));

        service.checkout(payments);
    }
}