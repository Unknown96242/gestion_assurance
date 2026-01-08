module org.ghost.gestion_assurance {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires javafx.base;
    requires com.jfoenix;


    opens org.ghost.gestion_assurance.entity;
    opens org.ghost.gestion_assurance.composants;
    opens org.ghost.gestion_assurance to javafx.fxml;

    exports org.ghost.gestion_assurance;
}