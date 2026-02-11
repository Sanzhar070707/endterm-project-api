package org.example.repository;

import org.example.model.Appointment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AppointmentRepository {
    private final List<Appointment> appointments = new ArrayList<>();

    public void create(Appointment appointment) {
        appointments.add(appointment);
    }

    public List<Appointment> getAll() {
        return appointments;
    }

    public Appointment getById(int id) {
        return appointments.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void update(int id, Appointment appointment) {
        Appointment existing = getById(id);
        if (existing != null) {
            appointments.remove(existing);
            appointments.add(appointment);
        }
    }

    public void delete(int id) {
        appointments.removeIf(a -> a.getId() == id);
    }
}