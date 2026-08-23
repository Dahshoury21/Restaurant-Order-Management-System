public class OrderItem {
    private MenuItem menu;
    private int quantity;

    public OrderItem(MenuItem menu, int quantity) {
        this.menu = menu;
        this.quantity = quantity;
    }

    public MenuItem getMenu() {
        return menu;
    }

    public int getQuantity() {
        return quantity;
    }

    public double calculateSubTotal(){
        return getMenu().getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "menu=" + menu +
                ", quantity=" + quantity +
                '}';
    }
}
