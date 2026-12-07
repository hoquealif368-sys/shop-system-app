import java.io.IOException;
import java.util.ArrayList;

// The "brain" of the shop: login, products and selling.
public class Shop {
    private ArrayList<Product> products;
    private ArrayList<User> users = new ArrayList<>();
    private FileHandler fileHandler = new FileHandler();

    public Shop() throws IOException, InvalidInputException {
        users.add(new Owner("owner", "1234"));
        users.add(new Cashier("cashier", "1234"));
        products = fileHandler.loadProducts();
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public User login(String username, String password) throws InvalidInputException {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.checkPassword(password)) {
                return user;
            }
        }
        throw new InvalidInputException("Wrong username or password.");
    }

    public void addProduct(String name, String priceText, String quantityText)
            throws InvalidInputException, IOException {
        if (name.trim().isEmpty() || name.contains(",")) {
            throw new InvalidInputException("Type a product name (no commas).");
        }
        double price;
        int quantity;
        try {
            price = Double.parseDouble(priceText.trim());
            quantity = Integer.parseInt(quantityText.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Price must be a number and quantity a whole number.");
        }
        if (price < 0 || quantity < 0) {
            throw new InvalidInputException("Price and quantity cannot be negative.");
        }
        products.add(new Product(name.trim(), price, quantity));
        fileHandler.saveProducts(products);
    }

    public void deleteProduct(Product product) throws IOException {
        products.remove(product);
        fileHandler.saveProducts(products);
    }

    // Sells a product and returns the receipt text.
    public String sell(Product product, String quantityText, Customer customer, User cashier)
            throws InvalidInputException, OutOfStockException, IOException {
        int quantity;
        try {
            quantity = Integer.parseInt(quantityText.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Quantity must be a whole number.");
        }
        if (quantity <= 0) {
            throw new InvalidInputException("Quantity must be at least 1.");
        }
        if (quantity > product.getQuantity()) {
            throw new OutOfStockException(
                    "Only " + product.getQuantity() + " of " + product.getName() + " left.");
        }

        product.setQuantity(product.getQuantity() - quantity);
        double total = product.getPrice() * quantity;

        String receipt = "----- RECEIPT -----\n"
                + "Customer: " + customer.getName() + "\n"
                + "Served by: " + cashier.getUsername() + " (" + cashier.getRole() + ")\n"
                + quantity + " x " + product.getName() + " at " + product.getPrice() + "\n"
                + "TOTAL: " + String.format("%.2f", total);

        fileHandler.saveProducts(products);
        fileHandler.saveReceipt(receipt);
        return receipt;
    }
}
