import java.io.IOException;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

// The JavaFX application. It loads the shop and shows the login window.
public class ShopApp extends Application {

    @Override
    public void start(Stage stage) {
        try {
            Shop shop = new Shop();
            stage.setTitle("Small Shop");
            new LoginScreen(stage, shop).show();
            stage.show();
        } catch (IOException | InvalidInputException e) {
            new Alert(Alert.AlertType.ERROR, "Could not load products: " + e.getMessage()).showAndWait();
            Platform.exit();
        }
    }
}
