package com.example.salon.barber;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barbers")
public class BarberController {

    private final BarberRepository barberRepository;

    public BarberController(BarberRepository barberRepository) {
        this.barberRepository = barberRepository;
    }

    @GetMapping
    public List<Barber> getAllBarbers() {
        return barberRepository.findAll();
    }

    @GetMapping("/{id}")
    public Barber getBarber(@PathVariable Long id) {
        return barberRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public Barber createBarber(@RequestBody Barber barber) {
        return barberRepository.save(barber);
    }

    @PutMapping("/{id}")
    public Barber updateBarber(@PathVariable Long id, @RequestBody Barber barber) {
        barber.setId(id);
        return barberRepository.save(barber);
    }

    @DeleteMapping("/{id}")
    public void deleteBarber(@PathVariable Long id) {
        barberRepository.deleteById(id);
    }
}
