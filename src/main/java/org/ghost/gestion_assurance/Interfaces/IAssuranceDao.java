package org.ghost.gestion_assurance.Interfaces;


import javafx.collections.ObservableList;
import org.ghost.gestion_assurance.entity.Assurance;

import java.util.List;

public interface IAssuranceDao {
    public void insert(Assurance assurance);
    public Assurance findById(int id);
    public List<Assurance> findAll();
    public void update(Assurance assurance);
    public void delete(int id);
    public ObservableList<Assurance> getAssuranceLike(String chaine);
}
