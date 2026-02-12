package org.ghost.gestion_assurance.entity;


import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "types")
public class TypeAssurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    @Column(name = "libelle")
    protected String libelle;

    @OneToMany(mappedBy = "typeAssurance", fetch = FetchType.EAGER)
    private List<Assurance> assurances;


    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
