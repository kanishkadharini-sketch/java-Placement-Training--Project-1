import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        OrderService service = new OrderService();

        int choice;

        do {
            System.out.println("\n===== FOOD ORDER MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Order");
            System.out.println("2. View Orders");
            System.out.println("3. Update Order Status");
            System.out.println("4. Delete Order");
            System.out.println("5. Cancel Order");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            try {
                choice = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Invalid choice. Enter a number.");
                sc.nextLine();
                choice = 0;
            }

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter Customer ID: ");
                        int customerId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String customerName = sc.nextLine();

                        System.out.print("Enter Phone Number: ");
                        String phone = sc.nextLine();

                        Customer customer = new Customer();
                        customer.setCustomerId(customerId);
                        customer.setCustomerName(customerName);
                        customer.setPhoneNumber(phone);

                        System.out.print("Enter Food ID: ");
                        int foodId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Food Name: ");
                        String foodName = sc.nextLine();

                        System.out.print("Enter Food Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();

                        FoodItem food = new FoodItem();
                        food.setFoodId(foodId);
                        food.setFoodName(foodName);
                        food.setPrice(price);

                        System.out.print("Enter Order ID: ");
                        int orderId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();
                        sc.nextLine();

                        Order order = new Order();
                        order.setOrderId(orderId);
                        order.setCustomer(customer);
                        order.setFoodItem(food);
                        order.setQuantity(quantity);
                        order.setOrderStatus("Placed");

                        service.createOrder(order);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (java.util.InputMismatchException e) {
                        System.out.println("Error: Invalid input type.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    service.viewOrders();
                    break;

                case 3:
                    System.out.print("Enter Order ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Status: ");
                    String status = sc.nextLine();

                    service.updateOrderStatus(updateId, status);
                    break;

                case 4:
                    System.out.print("Enter Order ID to Delete: ");
                    int deleteId = sc.nextInt();

                    service.deleteOrder(deleteId);
                    break;

                case 5:
                    System.out.print("Enter Order ID to Cancel: ");
                    int cancelId = sc.nextInt();

                    service.cancelOrder(cancelId);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}