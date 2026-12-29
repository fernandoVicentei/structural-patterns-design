package adapter;

public class Main {

    public static void main(String[] args) {
        ExternalPaymentService externalPayment = new ExternalPaymentService();
        PaymentAdapter paymentAdapter = new PaymentAdapter(externalPayment);
        PaymentProcessor paymentProcessor = paymentAdapter;
        paymentProcessor.pay(150.00);
    }
}