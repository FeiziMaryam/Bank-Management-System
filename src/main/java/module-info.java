module com.example.banker {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.banker to javafx.fxml;
    exports com.example.banker;
}