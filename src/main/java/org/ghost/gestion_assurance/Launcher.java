package org.ghost.gestion_assurance;

import javafx.application.Application;
import org.ghost.gestion_assurance.dao.AssuranceDao;

public class Launcher {
    public static void main(String[] args) {

        AssuranceDao assuranceDao = new AssuranceDao();
        Application.launch(HelloApplication.class, args);
    }
}
