module com.novel {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.novel;
    opens com.novel to javafx.fxml;
    opens com.novel.controller to javafx.fxml;
}