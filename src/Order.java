import java.util.ArrayList;

public class Order {
    private int orderId;
    private String customerName;
    private double total;
    private OrderStatus status;
    private ArrayList<OrderItem> items;

    public Order(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.total = 0.0;
        this.status = OrderStatus.PENDING;
        this.items = new ArrayList<>();
    }
    //methods

    public void calculateTotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum =sum + item.calculateSubTotal();
        }
        this.total = sum;
    }

    public boolean addItem(MenuItem menuItem,int quantity){
        if (this.status ==OrderStatus.CANCELLED || this.status == OrderStatus.COMPLETED){
            return false;
        }
        items.add(new OrderItem(menuItem,quantity));
        calculateTotal();
        return true;
    }

    public boolean removeItem(int menuItemId) {
        if (this.status == OrderStatus.COMPLETED || this.status == OrderStatus.CANCELLED) {
            return false;
        }
        for (int i = 0; i < items.size(); i++) {
            OrderItem currentItem = items.get(i);

            if (currentItem.getMenu().getId() == menuItemId) {
                items.remove(i);

                calculateTotal();
                return true;
            }
        }
        return false;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId + " | Customer: " + customerName + " | Status: " + status);
        if (items.isEmpty()) {
            System.out.println("No items added yet.");
        } else {
            for (OrderItem item : items) {
                System.out.println(" - " + item);
            }
        }
        System.out.println("Total =" + total);
    }

    // get & set

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<OrderItem> items) {
        this.items = items;
    }
}
