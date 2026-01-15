module org.example.p2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.p2 to javafx.fxml;
    exports org.example.p2;
}