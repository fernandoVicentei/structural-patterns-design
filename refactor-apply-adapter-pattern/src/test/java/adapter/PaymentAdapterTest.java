package adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PaymentAdapterTest {

    @Test
    void shouldDelegatePaymentToExternalService() {

        ExternalPaymentService externalService =
                mock(ExternalPaymentService.class);

        PaymentAdapter adapter =
                new PaymentAdapter(externalService);

        adapter.pay(150.00);

        verify(externalService).makePayment(150.00);
    }

    @Test
    void shouldWorkThroughPaymentProcessorInterface() {

        ExternalPaymentService externalService =
                mock(ExternalPaymentService.class);

        PaymentProcessor processor =
                new PaymentAdapter(externalService);

        processor.pay(200.00);

        verify(externalService).makePayment(200.00);
    }

}