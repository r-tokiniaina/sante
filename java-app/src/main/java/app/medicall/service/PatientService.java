package app.medicall.service;

import app.medicall.entity.Patient;
import app.medicall.exception.AppException;
import dev.tkspring.dao.Dao;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public class PatientService {

    public static List<Patient> findAll() throws AppException {
        try (Connection connection = ConnectionService.getConnection()) {
            return Dao.findAll(connection, Patient.class);
        }
        catch (Exception e) {
            throw new AppException(e);
        }
    }

    public static Optional<Patient> findById(Integer id) throws AppException {
        try (Connection connection = ConnectionService.getConnection()) {
            return Dao.findById(connection, Patient.class, id);
        }
        catch (Exception e) {
            throw new AppException(e);
        }
    }

    public static Patient insert(Patient patient) throws AppException {
        try (Connection connection = ConnectionService.getConnection()) {
            patient = Dao.insert(connection, patient);
            return patient;
        }
        catch (Exception e) {
            throw new AppException(e);
        }
    }

    public static Patient update(Patient patient) throws AppException {
        try (Connection connection = ConnectionService.getConnection()) {
            return Dao.update(connection, patient);
        }
        catch (Exception e) {
            throw new AppException(e);
        }
    }

    public static void deleteById(Integer id) throws AppException {
        try (Connection connection = ConnectionService.getConnection()) {
            Dao.deleteById(connection, Patient.class, id);
        }
        catch (Exception e) {
            throw new AppException(e);
        }
    }
}
