package com.example.salon.service;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceItemController {

    private final ServiceItemRepository serviceItemRepository;

    public ServiceItemController(ServiceItemRepository serviceItemRepository) {
        this.serviceItemRepository = serviceItemRepository;
    }

    @GetMapping
    public List<ServiceItem> getAllServices() {
        return serviceItemRepository.findAll();
    }

    @GetMapping("/barber/{barberId}")
    public List<ServiceItem> getServicesByBarber(@PathVariable Long barberId) {
        return serviceItemRepository.findByBarberId(barberId);
    }

    @PostMapping
    public ServiceItem createService(@RequestBody ServiceItem serviceItem) {
        return serviceItemRepository.save(serviceItem);
    }

    @PutMapping("/{id}")
    public ServiceItem updateService(@PathVariable Long id, @RequestBody ServiceItem serviceItem) {
        serviceItem.setId(id);
        return serviceItemRepository.save(serviceItem);
    }

    @DeleteMapping("/{id}")
    public void deleteService(@PathVariable Long id) {
        serviceItemRepository.deleteById(id);
    }
}
