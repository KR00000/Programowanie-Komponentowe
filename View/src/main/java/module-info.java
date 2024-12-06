module org.example.golsb {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.golsb to javafx.fxml;
    exports org.example.golsb;
}