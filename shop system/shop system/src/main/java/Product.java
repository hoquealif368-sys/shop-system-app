// DATA CLASS: holds the information of one product.
public class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    // This text is what the list on the screen shows.
    @Override
    public String toString() {
        return name + "   |   Price: " + price + "   |   In stock: " + quantity;
    }
}
