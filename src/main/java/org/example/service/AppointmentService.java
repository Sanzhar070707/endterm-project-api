package org.example.service;

import org.example.model.Appointment;
import org.example.repository.AppointmentRepository;
import org.example.exception.InvalidInputException;
import org.example.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository = new AppointmentRepository();

    // CREATE
    public void addAppointment(Appointment appointment) {
        try {
            appointment.validate();
            appointmentRepository.create(appointment);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }

    // READ ALL
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.getAll();
    }

    // READ BY ID
    public Appointment getAppointmentById(int id) {
        Appointment appointment = appointmentRepository.getById(id);
        if (appointment == null) {
            throw new ResourceNotFoundException("Appointment with ID " + id + " not found");
        }
        return appointment;
    }
}