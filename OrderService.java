import java.util.ArrayList;

public class OrderService {

    private ArrayList<Order> orders = new ArrayList<>();

    // Create Order
    public void createOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }
        if (order.getCustomer() == null) {
            throw new IllegalArgumentException("Customer is required.");
        }
        if (order.getFoodItem() == null) {
            throw new IllegalArgumentException("Food item is required.");
        }
        orders.add(order);
        System.out.println("Order placed successfully!");
    }

    // View Orders
    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        for (Order order : orders) {
            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Customer: " + order.getCustomer().getCustomerName());
            System.out.println("Food: " + order.getFoodItem().getFoodName());
            System.out.println("Quantity: " + order.getQuantity());
            System.out.println("Total Cost: " + order.getTotalCost());
            System.out.println("Status: " + order.getOrderStatus());
            System.out.println("----------------------");
        }
    }

    // Update Order Status
    public void updateOrderStatus(int orderId, String status) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                order.setOrderStatus(status);
                System.out.println("Order status updated!");
                return;
            }
        }
        System.out.println("Order not found!");
    }

    // Delete Order
    public void deleteOrder(int orderId) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                orders.remove(order);
                System.out.println("Order deleted!");
                return;
            }
        }
        System.out.println("Order not found!");
    }

    // Cancel Order
    public void cancelOrder(int orderId) {
        updateOrderStatus(orderId, " Cancelled");
    }
}