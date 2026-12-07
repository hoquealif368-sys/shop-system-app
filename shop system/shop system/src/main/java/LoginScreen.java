import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// JAVAFX: the login window.
public class LoginScreen {
    private Stage stage;
    private Shop shop;

    public LoginScreen(Stage stage, Shop shop) {
        this.stage = stage;
        this.shop = shop;
    }

    public void show() {
        Label title = new Label("Small Shop Login");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(220);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(220);

        Button loginButton = new Button("Login");
        Label hint = new Label("owner / 1234     or     cashier / 1234");

        // This runs when the Login button is clicked.
        loginButton.setOnAction(e -> {
            try {
                User user = shop.login(usernameField.getText(), passwordField.getText());
                new ShopScreen(stage, shop, user).show();
            } catch (InvalidInputException ex) {
                new Alert(Alert.AlertType.WARNING, ex.getMessage()).showAndWait();
            }
        });

        VBox box = new VBox(10, title, usernameField, passwordField, loginButton, hint);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(30));

        stage.setScene(new Scene(box, 450, 320));
    }
}
