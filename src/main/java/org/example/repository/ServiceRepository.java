package org.example.repository;

import org.example.model.Service;
import org.springframework.stereotype.Repository; // <--- добавляем импорт

import java.util.ArrayList;
import java.util.List;

@Repository   // <--- добавляем аннотацию
public class ServiceRepository {
    private final List<Service> services = new ArrayList<>();

    // CREATE
    public void create(Service service) {
        services.add(service);
    }

    // READ ALL
    public List<Service> getAll() {
        return services;
    }

    // READ BY ID
    public Service getById(int id) {
        return services.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // UPDATE
    public void update(int id, Service service) {
        Service existing = getById(id);
        if (existing != null) {
            services.remove(existing);
            services.add(service);
        }
    }

    // DELETE
    public void delete(int id) {
        services.removeIf(s -> s.getId() == id);
    }
}