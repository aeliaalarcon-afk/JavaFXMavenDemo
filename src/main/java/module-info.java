module cl.duoc.javafxmavendemo {
    requires javafx.controls;
    requires javafx.fxml;

    // FXML necesita acceso por reflexión al controlador
    opens cl.duoc.javafxmavendemo to javafx.fxml;
    exports cl.duoc.javafxmavendemo;
}
