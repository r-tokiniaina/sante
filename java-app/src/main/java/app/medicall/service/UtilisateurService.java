package app.medicall.service;

import app.medicall.entity.Utilisateur;
import app.medicall.exception.AppException;
import dev.tkspring.dao.Query;
import java.sql.Connection;
import java.util.Optional;

public class UtilisateurService {

    public static Optional<Utilisateur> findByLoginEtMotDePasse(String login, String motDePasse) throws AppException {
        Utilisateur u = new Utilisateur();
        u.setLogin(login);
        u.setMotDePasse(motDePasse);

        try (Connection connection = ConnectionService.getConnection()) {
            return Query.select(Utilisateur.class).whereEquals(u).run(connection).stream().findFirst();
        }
        catch (Exception e) {
            throw new AppException(e);
        }
    }
}
