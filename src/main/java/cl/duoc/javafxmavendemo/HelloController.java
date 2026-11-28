package cl.duoc.javafxmavendemo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Controlador de hello-view.fxml. El fx:id "welcomeText" del FXML
 * coincide con el atributo anotado con @FXML.
 */
public class HelloController {

    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("¡Bienvenido a JavaFX con FXML!");
    }
}
