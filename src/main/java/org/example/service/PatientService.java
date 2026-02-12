package org.example.service;

import org.example.model.Patient;
import org.example.repository.PatientRepository;
import org.example.exception.InvalidInputException;
import org.example.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository = new PatientRepository();

    // CREATE
    public void addPatient(Patient patient) {
        try {
            patient.validate(); // проверка через Validatable
            patientRepository.create(patient);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }

    // READ ALL
    public List<Patient> getAllPatients() {
        return patientRepository.getAll(); // возвращает только активных (is_deleted = false)
    }

    // READ BY ID
    public Patient getPatientById(int id) {
        Patient patient = patientRepository.getById(id);
        if (patient == null || patient.isDeleted()) {
            throw new ResourceNotFoundException("Patient with ID " + id + " not found or deleted");
        }
        return patient;
    }

    // UPDATE
    public void updatePatient(int id, Patient patient) {
        try {
            patient.validate();
            Patient existing = patientRepository.getById(id);
            if (existing == null || existing.isDeleted()) {
                throw new ResourceNotFoundException("Cannot update deleted or non-existing patient");
            }
            patientRepository.update(id, patient);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }

    // DELETE (soft delete)
    public void deletePatient(int id) {
        Patient existing = patientRepository.getById(id);
        if (existing == null || existing.isDeleted()) {
            throw new ResourceNotFoundException("Patient with ID " + id + " not found or already deleted");
        }
        patientRepository.delete(id); // ставим is_deleted = true
    }
}