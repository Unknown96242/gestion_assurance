package org.ghost.gestion_assurance.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.ghost.gestion_assurance.entity.Assurance;
import org.ghost.gestion_assurance.entity.TypeAssurance;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

public class TypeAssuranceDao {

    public ObservableList<String> findAllTypeAssuranceName() {
        EntityManager em = Database.getEntityManager();
        ObservableList<String> typeAssurances = FXCollections.observableArrayList();

        try{
            String jpql = "SELECT t.libelle from TypeAssurance t";
            TypedQuery<String> query = em.createQuery(jpql, String.class);

            typeAssurances.addAll(query.getResultList());
            return typeAssurances;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la récupération des types d'assurance", e);
        } finally {
            em.close();
        }

    }

    public TypeAssurance getAssuranceByName(String name){
        EntityManager em = Database.getEntityManager();

        try{
            String jpql = "SELECT t from TypeAssurance t WHERE LOWER(t.libelle) LIKE :chaine ";

            TypedQuery<TypeAssurance> query = em.createQuery(jpql, TypeAssurance.class);
            query.setParameter("chaine", "%" + name.toLowerCase() + "%");

            return query.getSingleResult();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'assurances", e);
        } finally {
            em.close();
        }
    }
}
