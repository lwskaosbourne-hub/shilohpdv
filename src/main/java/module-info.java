module com.shiloh.pdv {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.shiloh.pdv to javafx.fxml;
    exports com.shiloh.pdv;
}