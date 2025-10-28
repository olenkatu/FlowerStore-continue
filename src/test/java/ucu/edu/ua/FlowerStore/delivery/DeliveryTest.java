package ucu.edu.ua.FlowerStore.delivery;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DeliveryTest {
    @Test
    public void testDHLDelivery() {
        Delivery delivery = new DHLDeliveryStrategy();
        double result = delivery.delivery(500);
        assertEquals(50, result, "Problem with DHL delivery");
    }

    @Test
    public void testDHLDeliveryWithHighPrice() {
        Delivery delivery = new DHLDeliveryStrategy();
        double result = delivery.delivery(2000);
        assertEquals(50, result, "Problem with DHL delivery");
    }

    @Test
    public void testPostalDeliveryWithHighPrice() {
        Delivery delivery = new PostalDeliveryStrategy();
        double result = delivery.delivery(1500);
        assertEquals(0, result, "Problem with postal delivery");
    }

    @Test
    public void testPostalDeliveryWithLowPrice() {
        Delivery delivery = new PostalDeliveryStrategy();
        double result = delivery.delivery(500);
        assertEquals(100, result, "Problem with postal delivery");
    }

    @Test
    public void testPostalDeliveryAtThreshold() {
        Delivery delivery = new PostalDeliveryStrategy();
        double result = delivery.delivery(1000);
        assertEquals(100, result, "Problem with postal delivery");
    }

}