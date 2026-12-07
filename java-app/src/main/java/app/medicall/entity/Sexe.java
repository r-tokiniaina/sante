package app.medicall.entity;

import dev.tkspring.dao.annotation.Id;
import dev.tkspring.dao.annotation.Table;

@Table(name = "sexe")
public class Sexe {

    private @Id Integer id;
    private String libelle;

    public static final Integer ID_MASCULIN = 1;
    public static final Integer ID_FEMININ = 2;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}
