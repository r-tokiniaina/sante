package app.medicall.entity;

import dev.tkspring.dao.annotation.Column;
import dev.tkspring.dao.annotation.ForeignKey;
import dev.tkspring.dao.annotation.Id;
import dev.tkspring.dao.annotation.Table;

@Table(name = "utilisateur")
public class Utilisateur {

    private @Id Integer id;
    private String login;
    private String motDePasse;
    private @Column(name = "id_role") @ForeignKey Role role;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
