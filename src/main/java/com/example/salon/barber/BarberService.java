package com.example.salon.barber;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BarberService {

    private final BarberRepository barberRepository;

    public BarberService(BarberRepository barberRepository) {
        this.barberRepository = barberRepository;
    }

    public List<Barber> getAllBarbers() {
        return barberRepository.findAll();
    }

    public Barber createBarber(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new RuntimeException("Barber name cannot be empty");
        }

        // Check if exists by name (optional - add to repository if needed)
        String trimmedName = name.trim();
        Barber barber = new Barber();
        barber.setName(trimmedName);
        return barberRepository.save(barber);
    }

    public void deleteBarber(Long barberId) {
        if (!barberRepository.existsById(barberId)) {
            throw new RuntimeException("Barber not found with id: " + barberId);
        }
        barberRepository.deleteById(barberId);
    }
}
