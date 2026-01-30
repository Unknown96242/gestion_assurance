module org.ghost.gestion_assurance {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires java.sql;
    requires java.desktop;
    requires java.persistence;
    requires com.jfoenix;

    requires org.hibernate.orm.core;
    requires net.bytebuddy;
    requires java.naming;
    requires java.xml.bind;
//    requires org.ghost.gestion_assurance;

    opens org.ghost.gestion_assurance to javafx.fxml;
    opens org.ghost.gestion_assurance.entity to org.hibernate.orm.core, javafx.base;
    opens org.ghost.gestion_assurance.composants;
    opens org.ghost.gestion_assurance.dao to org.hibernate.orm.core;

    exports org.ghost.gestion_assurance;
}