import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

// FILE HANDLING: saves and loads the shop data in text files.
// products.txt has one product per line:  name,price,quantity
// sales.txt keeps all the receipts.
public class FileHandler {
    private static final String PRODUCTS_FILE = "products.txt";
    private static final String SALES_FILE = "sales.txt";

    public ArrayList<Product> loadProducts() throws IOException, InvalidInputException {
        ArrayList<Product> list = new ArrayList<>();
        File file = new File(PRODUCTS_FILE);
        if (!file.exists()) {
            return list;   // first run: no file yet, so no products
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    throw new InvalidInputException("products.txt is damaged: " + line);
                }
                try {
                    String name = parts[0];
                    double price = Double.parseDouble(parts[1]);
                    int quantity = Integer.parseInt(parts[2]);
                    list.add(new Product(name, price, quantity));
                } catch (NumberFormatException e) {
                    throw new InvalidInputException("products.txt has a bad number: " + line);
                }
            }
        }
        return list;
    }

    public void saveProducts(ArrayList<Product> list) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PRODUCTS_FILE))) {
            for (Product p : list) {
                writer.println(p.getName() + "," + p.getPrice() + "," + p.getQuantity());
            }
        }
    }

    // The "true" means: add to the end of the file, do not erase old receipts.
    public void saveReceipt(String receipt) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SALES_FILE, true))) {
            writer.println(receipt);
            writer.println("------------------------------");
        }
    }
}
