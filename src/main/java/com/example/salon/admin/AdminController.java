//package com.example.salon.admin;
//
//import com.example.salon.appointment.Appointment;
//import com.example.salon.appointment.AppointmentService;
//import com.example.salon.appointment.AppointmentStatus;
//import com.example.salon.barber.Barber;
//import com.example.salon.barber.BarberService;
//import com.example.salon.service.ServiceItem;
//import com.example.salon.service.ServiceItemService;
//import com.example.salon.user.User;
//import com.example.salon.user.UserService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//import java.util.HashMap;
//
//@RestController
//@RequestMapping("/api/admin")
//@PreAuthorize("hasRole('ADMIN')")
//@CrossOrigin(origins = "*")
//public class AdminController {
//
//    private final AppointmentService appointmentService;
//    private final BarberService barberService;
//    private final ServiceItemService serviceItemService;
//    private final UserService userService;
//
//    // Constructor injection (JDK 24 best practice)
//    public AdminController(AppointmentService appointmentService,
//                           BarberService barberService,
//                           ServiceItemService serviceItemService,
//                           UserService userService) {
//        this.appointmentService = appointmentService;
//        this.barberService = barberService;
//        this.serviceItemService = serviceItemService;
//        this.userService = userService;
//    }
//
//    @GetMapping("/dashboard/stats")
//    public ResponseEntity<Map<String, Object>> getDashboardStats() {
//        try {
//            var stats = new HashMap<String, Object>();
//
//            var allAppointments = appointmentService.getAllAppointments();
//            var allBarbers = barberService.getAllBarbers();
//            var allServices = serviceItemService.getAllServices();
//            var allUsers = userService.getAllUsers();
//
//            stats.put("totalAppointments", allAppointments.size());
//            stats.put("pendingAppointments", allAppointments.stream()
//                    .filter(appointment -> appointment.getStatus() == AppointmentStatus.PENDING)
//                    .count());
//            stats.put("approvedAppointments", allAppointments.stream()
//                    .filter(appointment -> appointment.getStatus() == AppointmentStatus.APPROVED)
//                    .count());
//            stats.put("rejectedAppointments", allAppointments.stream()
//                    .filter(appointment -> appointment.getStatus() == AppointmentStatus.REJECTED)
//                    .count());
//            stats.put("totalBarbers", allBarbers.size());
//            stats.put("totalServices", allServices.size());
//            stats.put("totalUsers", allUsers.size());
//
//            return ResponseEntity.ok(stats);
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @GetMapping("/appointments")
//    public ResponseEntity<List<Appointment>> getAllAppointments() {
//        try {
//            return ResponseEntity.ok(appointmentService.getAllAppointments());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @PostMapping("/appointments/{id}/approve")
//    public ResponseEntity<String> approveAppointment(@PathVariable Long id) {
//        try {
//            appointmentService.approveAppointment(id);
//            return ResponseEntity.ok("Appointment approved successfully");
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().body("Internal server error");
//        }
//    }
//
//    @PostMapping("/appointments/{id}/reject")
//    public ResponseEntity<String> rejectAppointment(@PathVariable Long id) {
//        try {
//            appointmentService.rejectAppointment(id);
//            return ResponseEntity.ok("Appointment rejected successfully");
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().body("Internal server error");
//        }
//    }
//
//    @DeleteMapping("/appointments/{id}")
//    public ResponseEntity<String> deleteAppointment(@PathVariable Long id) {
//        try {
//            appointmentService.deleteAppointment(id);
//            return ResponseEntity.ok("Appointment deleted successfully");
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().body("Internal server error");
//        }
//    }
//
//    @GetMapping("/barbers")
//    public ResponseEntity<List<Barber>> getAllBarbers() {
//        try {
//            return ResponseEntity.ok(barberService.getAllBarbers());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @PostMapping("/barbers")
//    public ResponseEntity<Barber> createBarber(@RequestBody BarberCreateRequest request) {
//        try {
//            var barber = barberService.createBarber(request.getName());
//            return ResponseEntity.ok(barber);
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().build();
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @DeleteMapping("/barbers/{id}")
//    public ResponseEntity<String> deleteBarber(@PathVariable Long id) {
//        try {
//            barberService.deleteBarber(id);
//            return ResponseEntity.ok("Barber deleted successfully");
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().body("Internal server error");
//        }
//    }
//
//    @GetMapping("/services")
//    public ResponseEntity<List<ServiceItem>> getAllServices() {
//        try {
//            return ResponseEntity.ok(serviceItemService.getAllServices());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @PostMapping("/services")
//    public ResponseEntity<ServiceItem> createService(@RequestBody ServiceCreateRequest request) {
//        try {
//            var service = serviceItemService.createService(
//                    request.getName(),
//                    request.getBarberId(),
//                    request.getPrice()
//            );
//            return ResponseEntity.ok(service);
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().build();
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @DeleteMapping("/services/{id}")
//    public ResponseEntity<String> deleteService(@PathVariable Long id) {
//        try {
//            serviceItemService.deleteService(id);
//            return ResponseEntity.ok("Service deleted successfully");
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().body("Internal server error");
//        }
//    }
//
//    @GetMapping("/users")
//    public ResponseEntity<List<User>> getAllUsers() {
//        try {
//            return ResponseEntity.ok(userService.getAllUsers());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @DeleteMapping("/users/{id}")
//    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
//        try {
//            userService.deleteUser(id);
//            return ResponseEntity.ok("User deleted successfully");
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().body("Internal server error");
//        }
//    }
//
//    // Record classes (JDK 24 feature)
//    public record BarberCreateRequest(String name) {
//        public String getName() {
//            return name;
//        }
//    }
//
//    public record ServiceCreateRequest(String name, Long barberId, Double price) {
//        public String getName() {
//            return name;
//        }
//
//        public Long getBarberId() {
//            return barberId;
//        }
//
//        public Double getPrice() {
//            return price;
//        }
//    }
//}
