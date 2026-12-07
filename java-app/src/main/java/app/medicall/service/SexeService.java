package app.medicall.service;

import app.medicall.entity.Sexe;
import app.medicall.exception.AppException;
import dev.tkspring.dao.Dao;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public class SexeService {

    public static List<Sexe> findAll() throws AppException {
        try (Connection connection = ConnectionService.getConnection()) {
            return Dao.findAll(connection, Sexe.class);
        }
        catch (Exception e) {
            throw new AppException(e);
        }
    }
}
