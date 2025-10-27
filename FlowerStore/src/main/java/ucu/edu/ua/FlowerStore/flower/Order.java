package ucu.edu.ua.FlowerStore.flower;

import java.util.ArrayList;
import java.util.List;

import ucu.edu.ua.FlowerStore.delivery.Delivery;
import ucu.edu.ua.FlowerStore.payment.Payment;

public class Order {
    private List<Item> items;
    private Delivery delivery;
    private Payment payment;

    public Order() {
        this.items = new ArrayList<>();
    }

    public double getOrderPrice() {
        double finalPrice = items.stream()
                .mapToDouble(Item::getPrice)
                .sum();

        finalPrice += delivery.delivery(finalPrice);
        return finalPrice;
    }
}