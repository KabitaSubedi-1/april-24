public class ShoppingCart {
    public static void main(String[] args) {
        CartItem item1 = new CartItem("Notebook", 3, 4.50);
        CartItem item2 = new CartItem("Pen", 5, 1.25);
        CartItem item3 = new CartItem("Backpack", 1, 28.00);

        printHeader();
        item1.printItemDetails();
        item2.printItemDetails();
        item3.printItemDetails();

        double subtotal = item1.calculateTotal() + item2.calculateTotal() + item3.calculateTotal();
        double discount = calculateDiscount(subtotal);
        double finalTotal = subtotal - discount;

        System.out.println("----------------------------");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Discount: $" + discount);
        System.out.println("Final Total: $" + finalTotal);
    }

    public static void printHeader() {
        System.out.println("Shopping Cart Program");
        System.out.println("----------------------------");
    }

    public static double calculateDiscount(double subtotal) {
        if (subtotal >= 50) {
            return subtotal * 0.10;
        }

        return 0;
    }
}

class CartItem {
    private String name;
    private int quantity;
    private double price;

    public CartItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public double calculateTotal() {
        return quantity * price;
    }

    public void printItemDetails() {
        System.out.println("Item: " + name);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: $" + price);
        System.out.println("Item Total: $" + calculateTotal());
        System.out.println("----------------------------");
    }
}
