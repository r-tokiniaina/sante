package app.medicall.entity;

import dev.tkspring.dao.annotation.Id;
import dev.tkspring.dao.annotation.Table;

@Table(name = "role")
public class Role {

    private @Id Integer id;
    private String code;
    private String libelle;

    public static final String CODE_ANONYME = "ANONYME";
    public static final String CODE_PATIENT = "PATIENT";
    public static final String CODE_MEDECIN = "MEDECIN";


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}
