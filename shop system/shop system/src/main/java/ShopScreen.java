import java.io.IOException;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// JAVAFX: the main window (product list, owner buttons, selling).
public class ShopScreen {
    private Stage stage;
    private Shop shop;
    private User user;
    private ListView<Product> productList = new ListView<>();

    public ShopScreen(Stage stage, Shop shop, User user) {
        this.stage = stage;
        this.shop = shop;
        this.user = user;
    }

    public void show() {
        // ----- top bar -----
        Label welcome = new Label("Logged in as " + user.getUsername() + " (" + user.getRole() + ")");
        Button logoutButton = new Button("Logout");
        logoutButton.setOnAction(e -> new LoginScreen(stage, shop).show());
        HBox topBar = new HBox(20, welcome, logoutButton);

        refreshList();

        // ----- owner part: add and delete products -----
        TextField nameField = new TextField();
        nameField.setPromptText("Product name");
        TextField priceField = new TextField();
        priceField.setPromptText("Price");
        TextField quantityField = new TextField();
        quantityField.setPromptText("Quantity");
        Button addButton = new Button("Add");
        Button deleteButton = new Button("Delete selected");

        addButton.setOnAction(e -> {
            try {
                shop.addProduct(nameField.getText(), priceField.getText(), quantityField.getText());
                nameField.clear();
                priceField.clear();
                quantityField.clear();
                refreshList();
            } catch (InvalidInputException | IOException ex) {
                showMessage(ex.getMessage());
            }
        });

        deleteButton.setOnAction(e -> {
            Product selected = productList.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showMessage("Click a product in the list first.");
                return;
            }
            try {
                shop.deleteProduct(selected);
                refreshList();
            } catch (IOException ex) {
                showMessage(ex.getMessage());
            }
        });

        HBox ownerBox = new HBox(8, nameField, priceField, quantityField, addButton, deleteButton);

        // POLYMORPHISM: we just ask the user. Owner says true, Cashier says false.
        ownerBox.setVisible(user.canManageProducts());
        ownerBox.setManaged(user.canManageProducts());

        // ----- selling part -----
        TextField sellQuantityField = new TextField("1");
        sellQuantityField.setPrefWidth(60);
        TextField customerField = new TextField();
        customerField.setPromptText("Customer name (optional)");
        Button sellButton = new Button("Sell");
        TextArea receiptArea = new TextArea();
        receiptArea.setEditable(false);
        receiptArea.setPrefRowCount(6);

        sellButton.setOnAction(e -> {
            Product selected = productList.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showMessage("Click a product in the list first.");
                return;
            }
            String customerName = customerField.getText().trim();
            if (customerName.isEmpty()) {
                customerName = "Walk-in customer";
            }
            try {
                String receipt = shop.sell(selected, sellQuantityField.getText(),
                        new Customer(customerName), user);
                receiptArea.setText(receipt);
                refreshList();
            } catch (InvalidInputException | OutOfStockException | IOException ex) {
                showMessage(ex.getMessage());
            }
        });

        HBox sellBox = new HBox(8, new Label("Quantity:"), sellQuantityField, customerField, sellButton);

        // ----- put everything on the window -----
        VBox center = new VBox(10, new Label("Products (click one to select it):"), productList,
                ownerBox, new Label("Sell the selected product:"), sellBox, receiptArea);

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(center);
        root.setPadding(new Insets(15));
        BorderPane.setMargin(center, new Insets(10, 0, 0, 0));

        stage.setScene(new Scene(root, 800, 600));
    }

    // Shows the latest products in the list.
    private void refreshList() {
        productList.getItems().setAll(shop.getProducts());
    }

    private void showMessage(String message) {
        new Alert(Alert.AlertType.WARNING, message).showAndWait();
    }
}
