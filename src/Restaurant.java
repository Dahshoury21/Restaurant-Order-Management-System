import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

public class Restaurant {
    private ArrayList<MenuItem> menu = new ArrayList<>();
    private LinkedList<Order> kitchenQueue = new LinkedList<>();
    private HashMap<Integer, Order> orders = new HashMap<>();
    private LinkedHashMap<Integer, Order> completedOrders = new LinkedHashMap<>();

    public boolean addMenuItem(int id, String price, double name, String category) {
        if (findMenuItem(id) != null)
            return false;
        menu.add(new MenuItem(id,name , price, category));
        return true;
    }

    public boolean removeMenuItem(int id) {
        Iterator<MenuItem> iterator = menu.iterator();
        while (iterator.hasNext()) {
            MenuItem item = iterator.next();
            if (item.getId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public void displayMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu is empty. ");
            return;
        }
        System.out.println(" Restaurant Menu ");
        for (MenuItem item : menu) {
            System.out.println(item);
        }
    }

    public MenuItem findMenuItem(int id) {
        for (MenuItem item : menu) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    public boolean createOrder(int orderId, String customerName) {
        if (orders.containsKey(orderId)) return false;
        Order newOrder = new Order(orderId, customerName);
        orders.put(orderId, newOrder);
        return true;
    }

    public boolean addItemToOrder(int orderId, int menuItemId, int quantity) {
        Order order = orders.get(orderId);
        MenuItem menuItem = findMenuItem(menuItemId);
        if (order == null || menuItem == null || quantity <= 0) return false;
        return order.addItem(menuItem, quantity);
    }

    public boolean removeItemFromOrder(int orderId, int menuItemId) {
        Order order = orders.get(orderId);
        if (order == null) return false;
        return order.removeItem(menuItemId);
    }

    public void displayOrder(int orderId) {
        Order order = orders.get(orderId);
        if (order != null) {
            order.displayOrder();
        } else {
            System.out.println("Order not found!");
        }
    }

    public boolean addOrderToKitchenQueue(int orderId) {
        Order order = orders.get(orderId);
        if (order == null || order.getStatus() != OrderStatus.PENDING) return false;
        order.setStatus(OrderStatus.IN_KITCHEN);
        kitchenQueue.addLast(order);
        return true;
    }

    public void processNextOrder() {
        if (kitchenQueue.isEmpty()) {
            System.out.println("Kitchen queue is empty. No orders to process.");
            return;
        }

        Order nextOrder = kitchenQueue.peek();
        if (nextOrder.getItems().isEmpty()) {
            System.out.println("This order (ID: " + nextOrder.getOrderId() + ") has no items and cannot be processed.");
            return;
        }

        kitchenQueue.poll();
        nextOrder.setStatus(OrderStatus.COMPLETED);
        completedOrders.put(nextOrder.getOrderId(), nextOrder);
        System.out.println("Processed Order ID " + nextOrder.getOrderId() + " successfully.");
    }

    public Order getOrder(int orderId) {
        return orders.get(orderId);
    }

    public void displayCompletedOrders() {
        if (completedOrders.isEmpty()) {
            System.out.println("No completed orders yet.");
            return;
        }
        System.out.println("\n--- Completed Orders (Order of Completion) ---");
        for (Order order : completedOrders.values()) {
            order.displayOrder();
        }
    }

    public boolean cancelOrder(int orderId) {
        Order order = orders.get(orderId);
        if (order == null) {
            System.out.println("Order not found.");
            return false;
        }

        if (order.getStatus() == OrderStatus.COMPLETED || order.getStatus() == OrderStatus.CANCELLED) {
            System.out.println("Cannot cancel order. It is already " + order.getStatus() + ".");
            return false;
        }

        if (order.getStatus() == OrderStatus.IN_KITCHEN) {
            kitchenQueue.remove(order);
        }

        order.setStatus(OrderStatus.CANCELLED);
        System.out.println("Order ID " + orderId + " has been cancelled.");
        return true;
    }
}