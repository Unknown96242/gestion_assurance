package org.ghost.gestion_assurance.dao;


import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    private final String server = "localhost";
    private final String username = "postgres";
    private final String password = "12345678";
    private final String bd = "gestion_assurance";
    private final String url = "jdbc:postgresql://"+server+":5432/"+bd;
    private  Connection conn = null;

    public Connection getConnection(){
        try{
            Class.forName("org.postgresql.Driver");
            if(conn==null){
                conn = DriverManager.getConnection(url,username,password);
                System.out.println("Connecté");
            }
        }catch (Exception ex){
            conn = null;
            System.out.println("Erreur "+ex);
        }
        return conn;
    }
}
