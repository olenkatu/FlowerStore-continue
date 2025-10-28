package ucu.edu.ua.FlowerStore.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ucu.edu.ua.FlowerStore.delivery.Delivery;
import ucu.edu.ua.FlowerStore.delivery.DHLDeliveryStrategy;
import ucu.edu.ua.FlowerStore.delivery.PostalDeliveryStrategy;

@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {

    @GetMapping("/postal")
    public String getPostalDelivery(@RequestParam double orderPrice) {
        Delivery delivery = new PostalDeliveryStrategy();
        double cost = delivery.delivery(orderPrice);
        return "Cost" + orderPrice + " is: $" + cost;
    }

    @GetMapping("/dhl")
    public String getDHLDelivery(@RequestParam double orderPrice) {
        Delivery delivery = new DHLDeliveryStrategy();
        double cost = delivery.delivery(orderPrice);
        return "Cost" + orderPrice + " is: $" + cost;
    }
}
