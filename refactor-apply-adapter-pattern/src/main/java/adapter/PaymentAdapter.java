package adapter;

public class PaymentAdapter implements PaymentProcessor {

    private final ExternalPaymentService paymentService;

    public PaymentAdapter( ExternalPaymentService paymentService ){
        this.paymentService = paymentService;
    }

    @Override
    public void pay(double amount){
        this.paymentService.makePayment(amount);
    }

}