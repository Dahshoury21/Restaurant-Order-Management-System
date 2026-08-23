import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();
        Scanner input = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println(" RESTAURANT ORDER MANAGEMENT ");
            System.out.println("1. Add Menu Item -> 2. Remove Menu Item -> 3. Display Menu -> 4. Search Menu Item");
            System.out.println("5. Create Order -> 6. Add Item to Order -> 7. Remove Item from Order -> 8. Display Order");
            System.out.println("9. Add Order to Kitchen Queue -> 10. Process Next Order");
            System.out.println("11. Search Order -> 12. Check Order Status -> 13. Display Completed Orders");
            System.out.println("14. Cancel Order -> 15. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Item ID: ");
                    int id = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter Name: ");
                    String name = input.nextLine();
                    System.out.print("Enter Price: ");
                    double price = input.nextDouble();
                    input.nextLine();
                    System.out.print("Enter Category: ");
                    String cat = input.nextLine();

                    if (restaurant.addMenuItem(id, name, price, cat)) {
                        System.out.println("Item added successfully.");
                    } else {
                        System.out.println("Failed: Duplicate Item ID.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Item ID to remove: ");
                    if (restaurant.removeMenuItem(input.nextInt())) {
                        System.out.println("Item removed.");
                    } else {
                        System.out.println("Item not found.");
                    }
                    break;

                case 3:
                    restaurant.displayMenu();
                    break;

                case 4:
                    System.out.print("Enter Item ID to search: ");
                    MenuItem item = restaurant.findMenuItem(input.nextInt());
                    if (item != null) {
                        System.out.println(item);
                    } else {
                        System.out.println("Item not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Order ID: ");
                    int orderId = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String customerName = input.nextLine();

                    if (restaurant.createOrder(orderId, customerName)) {
                        System.out.println("Order created successfully.");
                    } else {
                        System.out.println("Failed: Duplicate Order ID.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Order ID: ");
                    int oId = input.nextInt();
                    System.out.print("Enter Menu Item ID: ");
                    int mId = input.nextInt();
                    System.out.print("Enter Quantity: ");
                    int q = input.nextInt();

                    if (restaurant.addItemToOrder(oId, mId, q)) {
                        System.out.println("Item added to order.");
                    } else {
                        System.out.println("Failed: Check Order Status or Item ID.");
                    }
                    break;

                case 7:
                    System.out.print("Enter Order ID: ");
                    int remOrderId = input.nextInt();
                    System.out.print("Enter Menu Item ID to remove: ");
                    int remMenuId = input.nextInt();

                    if (restaurant.removeItemFromOrder(remOrderId, remMenuId)) {
                        System.out.println("Item removed from order.");
                    } else {
                        System.out.println("Failed to remove item.");
                    }
                    break;

                case 8:
                    System.out.print("Enter Order ID: ");
                    restaurant.displayOrder(input.nextInt());
                    break;

                case 9:
                    System.out.print("Enter Order ID to queue: ");
                    if (restaurant.addOrderToKitchenQueue(input.nextInt())) {
                        System.out.println("Order added to kitchen queue.");
                    } else {
                        System.out.println("Failed: Order not found or not in PENDING status.");
                    }
                    break;

                case 10:
                    restaurant.processNextOrder();
                    break;

                case 11:
                    System.out.print("Enter Order ID to search: ");
                    Order order11 = restaurant.getOrder(input.nextInt());
                    if (order11 != null) {
                        System.out.println("Found Order:");
                        order11.displayOrder();
                    } else {
                        System.out.println("Order not found.");
                    }
                    break;

                case 12:
                    System.out.print("Enter Order ID to check status: ");
                    Order order12 = restaurant.getOrder(input.nextInt());
                    if (order12 != null) {
                        System.out.println("Status: " + order12.getStatus());
                    } else {
                        System.out.println("Order not found.");
                    }
                    break;

                case 13:
                    restaurant.displayCompletedOrders();
                    break;

                case 14:
                    System.out.print("Enter Order ID to cancel: ");
                    restaurant.cancelOrder(input.nextInt());
                    break;

                case 15:
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
        input.close();
    }
}