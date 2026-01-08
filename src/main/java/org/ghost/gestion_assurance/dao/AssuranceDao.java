package org.ghost.gestion_assurance.dao;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.ghost.gestion_assurance.Interfaces.IAssuranceDao;
import org.ghost.gestion_assurance.entity.Assurance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AssuranceDao implements IAssuranceDao {

    private Connection conn;

    public AssuranceDao() {
        this.conn = new Database().getConnection();
    }

    @Override
    public void insert(Assurance assurance) {
        String sql = "INSERT INTO assurance (numero,prenom,montant) VALUES (?,?,?)";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1,assurance.getNumeroContrat());
            preparedStatement.setString(2,assurance.getNomClient());
            preparedStatement.setDouble(3,assurance.getMontantCotisation());
            preparedStatement.executeUpdate();
            //System.out.println("Nouvelle assurance "+assurance);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Assurance findById(int id) {
        String sql = "SELECT * FROM assurance WHERE id = ?";

        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setInt(1,id);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()){
                return toAssurance(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    private Assurance toAssurance(ResultSet rs) throws SQLException {
        Assurance a = new Assurance();

        a.setNomClient(rs.getString("prenom"));
        a.setMontantCotisation(rs.getDouble("montant"));
        a.setNumeroContrat(rs.getString("numero"));
        a.setId(rs.getInt("id"));


        return a;
    }

    @Override
    public ObservableList<Assurance> findAll() {
        ObservableList<Assurance> assurances = FXCollections.observableArrayList();
        String sql = "SELECT * FROM assurance";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()){
                Assurance a = toAssurance(rs);
                assurances.add(a);
            }
            return assurances;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void update(Assurance assurance) {
        String sql = "UPDATE assurance SET prenom= ?, montant=?, numero=? WHERE id=?";

        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setString(1, assurance.getNomClient());
            preparedStatement.setDouble(2, assurance.getMontantCotisation());
            preparedStatement.setString(3, assurance.getNumeroContrat());
            preparedStatement.setInt(4,assurance.getId());

            preparedStatement.executeUpdate();
            System.out.println("Assurance "+assurance.getNumeroContrat()+" mis à jour");


        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM assurance where id= ?";

        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            preparedStatement.executeUpdate();

//            System.out.println("Assurance "+assurance.getNumeroContrat()+" supprimée");
        }catch (Exception e){
            throw new RuntimeException(e);
        }

    }

    @Override
    public ObservableList<Assurance> getAssuranceLike(String chaine) {
        String sql = "SELECT * FROM assurance WHERE lower(prenom) LIKE ? OR lower(numero) LIKE ?";
        ObservableList<Assurance> assurances = FXCollections.observableArrayList();

        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1,'%'+chaine+'%');
            preparedStatement.setString(2,'%'+chaine+'%');
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()){
                Assurance a = toAssurance(rs);
                assurances.add(a);
            }
            return assurances;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
