module org.example.zdarzenia {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.zdarzenia to javafx.fxml;
    exports org.example.zdarzenia;
}