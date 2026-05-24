module ru.university.laba1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example to javafx.fxml;
    exports org.example;

    opens org.example.works.converter.app to javafx.graphics;
    exports org.example.works.converter.app;

    opens org.example.works.converter.controller to javafx.fxml;
}
