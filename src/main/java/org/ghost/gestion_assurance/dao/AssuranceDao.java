package org.ghost.gestion_assurance.dao;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.ghost.gestion_assurance.Interfaces.IAssuranceDao;
import org.ghost.gestion_assurance.entity.Assurance;

import javax.persistence.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AssuranceDao implements IAssuranceDao {



    @Override
    public void insert(Assurance assurance) {

        EntityManager em = Database.getEntityManager();
        EntityTransaction trans = em.getTransaction();

        try{

            trans.begin();//ouvrir la transaction

            em.persist(assurance);

            trans.commit(); //valider la transaction
        }  catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback(); // Annuler en cas d'erreur
            }
            throw new RuntimeException("Erreur lors de la création", e);
        } finally {
            em.close(); // Toujours fermer !
        }
//        String sql = "INSERT INTO assurance (numero,prenom,montant) VALUES (?,?,?)";
//        try {
//            PreparedStatement preparedStatement = conn.prepareStatement(sql);
//            preparedStatement.setString(1,assurance.getNumeroContrat());
//            preparedStatement.setString(2,assurance.getNomClient());
//            preparedStatement.setDouble(3,assurance.getMontantCotisation());
//            preparedStatement.executeUpdate();
//            //System.out.println("Nouvelle assurance "+assurance);
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
    }

    @Override
    public Assurance findById(int id) {
        EntityManager em = Database.getEntityManager();
        try{
            return em.find(Assurance.class, id);
        } finally {
            em.close();
        }
//        String sql = "SELECT * FROM assurance WHERE id = ?";
//
//        try {
//            PreparedStatement preparedStatement = conn.prepareStatement(sql);
//            preparedStatement.setInt(1,id);
//            ResultSet rs = preparedStatement.executeQuery();
//
//            while (rs.next()){
//                return toAssurance(rs);
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
    }

    @Override
    public ObservableList<Assurance> findAll() {
        EntityManager em = Database.getEntityManager();
        ObservableList<Assurance> assurances = FXCollections.observableArrayList();

        try{
            String jpql = "SELECT a from Assurance a";
            TypedQuery<Assurance> query = em.createQuery(jpql, Assurance.class);

            assurances.addAll(query.getResultList());
            return assurances;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la récupération des assurances", e);
        } finally {
            em.close();
        }

//        String sql = "SELECT * FROM assurance";
//        try {
//            PreparedStatement preparedStatement = conn.prepareStatement(sql);
//            ResultSet rs = preparedStatement.executeQuery();
//            while (rs.next()){
//                Assurance a = toAssurance(rs);
//                assurances.add(a);
//            }
//            return assurances;
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
    }

    @Override
    public void update(Assurance assurance) {
        EntityManager em = Database.getEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();

            em.merge(assurance); // Fusionne les changements

            trans.commit();
            System.out.println("Assurance mise à jour");

        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw new RuntimeException("Erreur lors de la mise à jour", e);
        } finally {
            em.close();
        }
//        String sql = "UPDATE assurance SET prenom= ?, montant=?, numero=? WHERE id=?";
//
//        try {
//            PreparedStatement preparedStatement = conn.prepareStatement(sql);
//
//            preparedStatement.setString(1, assurance.getNomClient());
//            preparedStatement.setDouble(2, assurance.getMontantCotisation());
//            preparedStatement.setString(3, assurance.getNumeroContrat());
//            preparedStatement.setInt(4,assurance.getId());
//
//            preparedStatement.executeUpdate();
//            System.out.println("Assurance "+assurance.getNumeroContrat()+" mis à jour");
//
//
//        }catch (Exception e){
//            throw new RuntimeException(e);
//        }
    }

    @Override
    public void delete(int id) {
        EntityManager em = Database.getEntityManager();
        EntityTransaction trans = em.getTransaction();

        try {
            trans.begin();

            Assurance assurance = em.find(Assurance.class, id);
            if (assurance != null) {
                em.remove(assurance); // Supprimer
            } else {
                throw new RuntimeException("Assurance introuvable avec l'ID : " + id);
            }

            trans.commit();
            System.out.println("Assurance supprimée");

        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw new RuntimeException("Erreur lors de la suppression", e);
        } finally {
            em.close();
        }
//        String sql = "DELETE FROM assurance where id= ?";
//
//        try {
//            PreparedStatement preparedStatement = conn.prepareStatement(sql);
//            preparedStatement.setInt(1, id);
//
//            preparedStatement.executeUpdate();
//
//            System.out.println("Assurance "+assurance.getNumeroContrat()+" supprimée");
//        }catch (Exception e){
//            throw new RuntimeException(e);
//        }

    }

    @Override
    public ObservableList<Assurance> getAssuranceLike(String chaine) {
        EntityManager em = Database.getEntityManager();
//        String sql = "SELECT * FROM assurance WHERE lower(nom) LIKE ? OR lower(numero) LIKE ?";
        ObservableList<Assurance> assurances = FXCollections.observableArrayList();

        try {
            String jpql = "SELECT a FROM Assurance a WHERE LOWER(a.nomClient) LIKE :chaine OR LOWER(a.numeroContrat) LIKE :chaine";
            TypedQuery<Assurance> query = em.createQuery(jpql, Assurance.class);
            query.setParameter("chaine", "%" + chaine.toLowerCase() + "%");
            assurances.addAll(query.getResultList());
            return assurances;
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("Erreur lors de la recherche d'assurances", e);
        }finally {
            em.close();
        }

//        try {
//            PreparedStatement preparedStatement = conn.prepareStatement(sql);
//            preparedStatement.setString(1,'%'+chaine+'%');
//            preparedStatement.setString(2,'%'+chaine+'%');
//            ResultSet rs = preparedStatement.executeQuery();
//            while (rs.next()){
//                Assurance a = toAssurance(rs);
//                assurances.add(a);
//            }
//            return assurances;
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
    }


}
