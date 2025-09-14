package com.example.salon.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceItemService {

    private final ServiceItemRepository serviceItemRepository;

    public ServiceItemService(ServiceItemRepository serviceItemRepository) {
        this.serviceItemRepository = serviceItemRepository;
    }

    public List<ServiceItem> getAllServices() {
        return serviceItemRepository.findAll();
    }

    public ServiceItem getServiceById(Long id) {
        return serviceItemRepository.findById(id).orElse(null);
    }

    // ADD THIS METHOD
    public List<ServiceItem> getServicesByBarberId(Long barberId) {
        return serviceItemRepository.findAll().stream()
                .filter(service -> service.getBarber() != null && service.getBarber().getId().equals(barberId))
                .collect(Collectors.toList());
    }

    public ServiceItem saveService(ServiceItem serviceItem) {
        return serviceItemRepository.save(serviceItem);
    }

    public void deleteService(Long id) {
        serviceItemRepository.deleteById(id);
    }
}
