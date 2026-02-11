package org.example.controller;

import org.example.model.Service;
import org.example.service.ServiceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @GetMapping
    public List<Service> getAllServices() {
        return serviceService.getAllServices();
    }

    @GetMapping("/{id}")
    public Service getServiceById(@PathVariable int id) {
        return serviceService.getServiceById(id);
    }

    @PostMapping
    public void addService(@RequestBody Service service) {
        serviceService.addService(service);
    }

    @PutMapping("/{id}")
    public void updateService(@PathVariable int id, @RequestBody Service service) {
        serviceService.updateService(id, service);
    }

    @DeleteMapping("/{id}")
    public void deleteService(@PathVariable int id) {
        serviceService.deleteService(id);
    }
}