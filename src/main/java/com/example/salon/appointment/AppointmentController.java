package com.example.salon.appointment;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/appointments")
    public ResponseEntity<Appointment> createAppointment(
            @RequestBody CreateAppointmentRequest request) {

        try {
            // For now, use a default username (we'll fix this when we add security back)
            Appointment appointment = appointmentService.createAppointment(
                    "user", // Default username for testing
                    request.getServiceItemId(),
                    request.getDateTime(),
                    request.getNotes()
            );
            return ResponseEntity.ok(appointment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/appointments/user/{username}")
    public ResponseEntity<List<Appointment>> getUserAppointments(@PathVariable String username) {
        try {
            List<Appointment> appointments = appointmentService.getUserAppointments(username);
            return ResponseEntity.ok(appointments);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        try {
            List<Appointment> appointments = appointmentService.getAllAppointments();
            return ResponseEntity.ok(appointments);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // REMOVED: All /admin/appointments endpoints to avoid conflicts with AdminController
    // The AdminController will handle all admin operations

    // DTO class
    public static class CreateAppointmentRequest {
        private Long serviceItemId;
        private LocalDateTime dateTime;
        private String notes;

        public CreateAppointmentRequest() {}

        public Long getServiceItemId() {
            return serviceItemId;
        }

        public void setServiceItemId(Long serviceItemId) {
            this.serviceItemId = serviceItemId;
        }

        public LocalDateTime getDateTime() {
            return dateTime;
        }

        public void setDateTime(LocalDateTime dateTime) {
            this.dateTime = dateTime;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }
    }
}
