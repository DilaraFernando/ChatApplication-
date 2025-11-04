module lk.ijse.chatapplication {
    requires javafx.controls;
    requires javafx.fxml;


    opens lk.ijse.chatapplication.Controller to javafx.fxml;
    exports lk.ijse.chatapplication;
}