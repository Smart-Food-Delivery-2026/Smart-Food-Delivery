package org.example;

import io.github.cdimascio.dotenv.Dotenv;
import org.example.Entities.*;
import org.example.service.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.load();

        String username = dotenv.get("EMAIL_USERNAME");
        String password = dotenv.get("EMAIL_PASSWORD");

        if (username == null || password == null ||
                username.trim().isEmpty() || password.trim().isEmpty()) {
            throw new IllegalStateException("Email credentials are missing.");
        }

        NotificationService emailService =
                new EmailService(username, password);

        OrderService orderService =
                new OrderService(emailService);

        Restaurant restaurant =
                new Restaurant("Test Restaurant", true);


        MenuItem menuItem =
                new MenuItem("Burger", 10.0, true);

        restaurant.addMenuItem(menuItem);


        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(menuItem, 2));


        List<String> validZones = new ArrayList<>();
        validZones.add("Nablus - Rafidia");

        DeliveryDetails details = new DeliveryDetails(
                "Nablus - Rafidia",
                validZones,
                OrderType.STANDARD,
                null
        );
        Order order = orderService.placeOrder(
                "EMAIL-001",
                restaurant,
                items,
                10.0,
                details,
                "sondos.yaseen85@gmail.com"
        );

        System.out.println("Order created successfully!");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Total: " + order.calculateTotal());

        order.changeStatus(OrderStatus.CONFIRMED);
    }

}