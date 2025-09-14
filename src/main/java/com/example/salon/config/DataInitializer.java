package com.example.salon.config;

import com.example.salon.user.Role;
import com.example.salon.user.User;
import com.example.salon.user.UserRepository;
import com.example.salon.barber.Barber;
import com.example.salon.barber.BarberRepository;
import com.example.salon.service.ServiceItem;
import com.example.salon.service.ServiceItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BarberRepository barberRepository;
    private final ServiceItemRepository serviceItemRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           BarberRepository barberRepository,
                           ServiceItemRepository serviceItemRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.barberRepository = barberRepository;
        this.serviceItemRepository = serviceItemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create default admin user
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@salon.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ROLE_ADMIN);
            userRepository.save(admin);
            System.out.println("Default admin user created: admin / admin123");
        }

        // Create default user
        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setEmail("user@salon.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole(Role.ROLE_USER);
            userRepository.save(user);
            System.out.println("Default user created: user / user123");
        }

        // Create default barbers
        if (barberRepository.count() == 0) {
            Barber barber1 = new Barber();
            barber1.setName("John Smith");
            barberRepository.save(barber1);

            Barber barber2 = new Barber();
            barber2.setName("Mike Johnson");
            barberRepository.save(barber2);

            System.out.println("Default barbers created");

            // Create default services
            ServiceItem service1 = new ServiceItem();
            service1.setName("Haircut");
            service1.setBarber(barber1);
            service1.setPrice(300.0);
            serviceItemRepository.save(service1);

            ServiceItem service2 = new ServiceItem();
            service2.setName("Beard Trim");
            service2.setBarber(barber1);
            service2.setPrice(150.0);
            serviceItemRepository.save(service2);

            ServiceItem service3 = new ServiceItem();
            service3.setName("Hair Wash & Style");
            service3.setBarber(barber2);
            service3.setPrice(200.0);
            serviceItemRepository.save(service3);

            System.out.println("Default services created");
        }
    }
}
