package com.example.salon.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ServiceItemController {

    private final ServiceItemService serviceItemService;

    public ServiceItemController(ServiceItemService serviceItemService) {
        this.serviceItemService = serviceItemService;
    }

    @GetMapping("/services")
    public ResponseEntity<List<ServiceItem>> getAllServices() {
        try {
            List<ServiceItem> services = serviceItemService.getAllServices();
            return ResponseEntity.ok(services);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/services/{id}")
    public ResponseEntity<ServiceItem> getServiceById(@PathVariable Long id) {
        try {
            ServiceItem service = serviceItemService.getServiceById(id);
            if (service != null) {
                return ResponseEntity.ok(service);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // ADD THIS: Get services by barber ID
    @GetMapping("/services/barber/{barberId}")
    public ResponseEntity<List<ServiceItem>> getServicesByBarberId(@PathVariable Long barberId) {
        try {
            List<ServiceItem> services = serviceItemService.getServicesByBarberId(barberId);
            return ResponseEntity.ok(services);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
