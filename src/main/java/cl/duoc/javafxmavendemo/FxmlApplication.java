package cl.duoc.javafxmavendemo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Paso 8 (opcional): la escena se describe en un archivo FXML
 * (src/main/resources) y el comportamiento vive en HelloController.
 */
public class FxmlApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(FxmlApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(loader.load(), 500, 300);
        stage.setTitle("JavaFX con FXML");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
