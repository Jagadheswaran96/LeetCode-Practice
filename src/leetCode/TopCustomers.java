package leetCode;

import java.util.*;

public class TopCustomers {

    // Nested class for Order
    static class Order {
        int orderId;
        int customerId;
        String productName;
        double price;
        int quantity;

        Order(int orderId, int customerId, String productName, double price, int quantity) {
            this.orderId = orderId;
            this.customerId = customerId;
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        double getPurchaseValue() {
            return price * quantity;
        }
    }

    public static void main(String[] args) {
    	
        List<Order> orders = new ArrayList<>();

        // Sample data
        orders.add(new Order(1, 101, "Laptop", 50000, 1));
        orders.add(new Order(2, 102, "Phone", 20000, 2));
        orders.add(new Order(3, 103, "Tablet", 15000, 3));
        orders.add(new Order(4, 101, "Mouse", 1000, 5));
        orders.add(new Order(5, 102, "Headphones", 3000, 4));
        orders.add(new Order(6, 104, "Monitor", 12000, 2));

        // Aggregate totals per customer
        Map<Integer, Double> customerTotals = new HashMap<>();
        // Track top product per customer
        Map<Integer, Order> topProductPerCustomer = new HashMap<>();

        for (Order order : orders) {
            int custId = order.customerId;
            double newTotal = customerTotals.getOrDefault(custId, 0.0) + order.getPurchaseValue();
            customerTotals.put(custId, newTotal);

            // Track top product
            if (!topProductPerCustomer.containsKey(custId) ||
                order.getPurchaseValue() > topProductPerCustomer.get(custId).getPurchaseValue()) {
                topProductPerCustomer.put(custId, order);
            }
        }

        // Sort customers by total purchase value
        List<Map.Entry<Integer, Double>> sortedCustomers = new ArrayList<>(customerTotals.entrySet());
        sortedCustomers.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        // Print top 3 customers and their top product
        System.out.println("Top 3 Customers by Purchase Value:");
        for (int i = 0; i < Math.min(3, sortedCustomers.size()); i++) {
            Map.Entry<Integer, Double> entry = sortedCustomers.get(i);
            int custId = entry.getKey();
            Order topProduct = topProductPerCustomer.get(custId);
            System.out.println("Customer ID: " + custId +
                               ", Total Purchase: " + entry.getValue() +
                               ", Top Product: " + topProduct.productName +
                               " (Value: " + topProduct.getPurchaseValue() + ")");
        }
    }
}
