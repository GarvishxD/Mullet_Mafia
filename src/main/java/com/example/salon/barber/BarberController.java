package com.example.salon.barber;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/barbers")
@CrossOrigin(origins = "*")
public class BarberController {

    private final BarberService barberService;

    public BarberController(BarberService barberService) {
        this.barberService = barberService;
    }

    @GetMapping
    public ResponseEntity<List<Barber>> getAllBarbers() {
        try {
            List<Barber> barbers = barberService.getAllBarbers();
            return ResponseEntity.ok(barbers);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<Barber> createBarber(@RequestBody CreateBarberRequest request) {
        try {
            Barber barber = barberService.createBarber(request.getName());
            return ResponseEntity.ok(barber);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBarber(@PathVariable("id") Long id) {
        try {
            barberService.deleteBarber(id);
            return ResponseEntity.ok("Barber deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // DTO class
    public static class CreateBarberRequest {
        private String name;

        public CreateBarberRequest() {}

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}
