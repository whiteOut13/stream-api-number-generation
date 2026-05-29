package com.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0));

        // Группировка по продуктам
        Map<String, List<Order>> products = orders.stream()
                .collect(Collectors.groupingBy(Order::getProduct));

        products.forEach((product, orderList) -> {
            System.out.println(product + ":");
            orderList.forEach(order -> System.out.println(" " + order.getProduct() + " " + order.getCost()));
        });

        System.out.println(" ");

        // Общая стоимость заказов
        Map<String, Double> totalCost = orders.stream()
                .collect(Collectors.groupingBy(Order::getProduct, Collectors.summingDouble(Order::getCost)));

        totalCost.forEach((product, total) -> {
            System.out.println(product + ": " + total);
        });

        System.out.println(" ");

        // По убыванию общей стоимости
        List<Map.Entry<String, Double>> sortedProducts = totalCost.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toList());
        sortedProducts.forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

        System.out.println(" ");

        // Три самых дорогих продукта
        List<Order> sortedOrders1 = orders.stream()
                .sorted(Comparator.comparing(Order::getCost).reversed())
                .limit(3)
                .collect(Collectors.toList());

        sortedOrders1.forEach(order -> System.out.println(order.getProduct() + ": " + order.getCost()));

        //Общая стоимость 
        double totalCoast = sortedOrders1.stream()
                .mapToDouble(Order::getCost)
                .sum();

        System.out.println(totalCoast);
    }
}
