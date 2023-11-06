module ml.supmanagement.supdesk.update {
    requires javafx.controls;
    requires javafx.fxml;

    requires net.synedra.validatorfx;
    requires org.update4j;
    requires MaterialFX;

    opens ml.supmanagement.supdesk.update to javafx.fxml;
    exports ml.supmanagement.supdesk.update;
}