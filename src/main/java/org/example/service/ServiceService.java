package org.example.service;

import org.example.model.Service;
import org.example.repository.ServiceRepository;
import org.example.exception.InvalidInputException;
import org.example.exception.ResourceNotFoundException;

import java.util.List;

// Используем полный путь вместо импорта
@org.springframework.stereotype.Service
public class ServiceService {
    private final ServiceRepository serviceRepository = new ServiceRepository();

    // CREATE
    public void addService(Service service) {
        try {
            service.validate();
            serviceRepository.create(service);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }

    // READ ALL
    public List<Service> getAllServices() {
        return serviceRepository.getAll();
    }

    // READ BY ID
    public Service getServiceById(int id) {
        Service service = serviceRepository.getById(id);
        if (service == null) {
            throw new ResourceNotFoundException("Service with ID " + id + " not found");
        }
        return service;
    }

    // UPDATE
    public void updateService(int id, Service service) {
        try {
            service.validate();
            serviceRepository.update(id, service);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }

    // DELETE
    public void deleteService(int id) {
        serviceRepository.delete(id);
    }
}