package org.example.repository;

import org.example.model.Patient;
import org.example.utils.DatabaseConnection;
import org.example.exception.DatabaseOperationException;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PatientRepository implements CrudRepository<Patient> {

    @Override
    public void create(Patient patient) {
        String sql = "INSERT INTO patients (first_name, last_name, birth_date, phone, is_deleted) VALUES (?, ?, ?, ?, false)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, patient.getFirstName());
            stmt.setString(2, patient.getLastName());
            stmt.setDate(3, Date.valueOf(patient.getBirthDate()));
            stmt.setString(4, patient.getPhone());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error creating patient", e);
        }
    }

    @Override
    public List<Patient> getAll() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients WHERE is_deleted = false";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getDate("birth_date").toLocalDate(),
                        rs.getString("phone")
                );
                p.setDeleted(rs.getBoolean("is_deleted"));
                patients.add(p);
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching patients", e);
        }
        return patients;
    }

    @Override
    public Patient getById(int id) {
        String sql = "SELECT * FROM patients WHERE patient_id = ? AND is_deleted = false";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getDate("birth_date").toLocalDate(),
                        rs.getString("phone")
                );
                p.setDeleted(rs.getBoolean("is_deleted"));
                return p;
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching patient by ID", e);
        }
        return null;
    }

    @Override
    public void update(int id, Patient patient) {
        String sql = "UPDATE patients SET first_name = ?, last_name = ?, birth_date = ?, phone = ? WHERE patient_id = ? AND is_deleted = false";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, patient.getFirstName());
            stmt.setString(2, patient.getLastName());
            stmt.setDate(3, Date.valueOf(patient.getBirthDate()));
            stmt.setString(4, patient.getPhone());
            stmt.setInt(5, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error updating patient", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "UPDATE patients SET is_deleted = true WHERE patient_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error soft deleting patient", e);
        }
    }
}