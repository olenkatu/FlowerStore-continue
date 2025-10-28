package ucu.edu.ua.FlowerStore.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ucu.edu.ua.FlowerStore.payment.CreditCardPaymentStrategy;
import ucu.edu.ua.FlowerStore.payment.PayPalPaymentStrategy;
import ucu.edu.ua.FlowerStore.payment.Payment;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @GetMapping("/creditcard")
    public String payCreditCard(@RequestParam double price) {
        Payment payment = new CreditCardPaymentStrategy();
        double amount = payment.pay(price);
        return "Paid" + amount + " with Credit Card";
    }

    @GetMapping("/paypal")
    public String payPayPal(@RequestParam double price) {
        Payment payment = new PayPalPaymentStrategy();
        double amount = payment.pay(price);
        return "Paid" + amount + " with PayPal";
    }
}
