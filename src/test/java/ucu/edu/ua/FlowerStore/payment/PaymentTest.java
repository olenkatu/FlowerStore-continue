package ucu.edu.ua.FlowerStore.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentTest {

    @Test
    public void testDifferentPayment() {
        Payment creditCard = new CreditCardPaymentStrategy();
        Payment payPal = new PayPalPaymentStrategy();
        double price = 168.0;

        assertEquals(creditCard.pay(price), payPal.pay(price),
                "Problem different payment dtratefies");
    }

    @Test
    public void testPayPal() {
        Payment payment = new PayPalPaymentStrategy();
        double price = 564.0;
        double result = payment.pay(price);
        assertEquals(price, result, "Problem with PayPal payment");
    }

    @Test
    public void testPayPalSmallAmount() {
        Payment payment = new PayPalPaymentStrategy();
        double price = 8.0;
        double result = payment.pay(price);
        assertEquals(price, result, "Problem with PayPal payment and small amounts");
    }

    @Test
    public void testCreditCard() {
        Payment payment = new CreditCardPaymentStrategy();
        double price = 65.0;
        double result = payment.pay(price);
        assertEquals(price, result, "Problem with credit card payment");
    }

    @Test
    public void testCreditCardLargeAmount() {
        Payment payment = new CreditCardPaymentStrategy();
        double price = 1656.0;
        double result = payment.pay(price);
        assertEquals(price, result, "Problem with credit card and large amount");
    }

}
