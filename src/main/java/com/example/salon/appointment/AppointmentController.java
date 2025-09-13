package com.example.salon.appointment;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/api/appointments")
    public ResponseEntity<Appointment> createAppointment(
            @RequestBody CreateAppointmentRequest request,
            Authentication authentication) {

        Appointment appointment = appointmentService.createAppointment(
                authentication.getName(),
                request.getServiceItemId(),
                request.getDateTime(),
                request.getNotes()
        );

        return ResponseEntity.ok(appointment);
    }

    @GetMapping("/api/appointments/my")
    public List<Appointment> getMyAppointments(Authentication authentication) {
        return appointmentService.getUserAppointments(authentication.getName());
    }

    @GetMapping("/api/admin/appointments")
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @PostMapping("/api/admin/appointments/{id}/approve")
    public ResponseEntity<Appointment> approveAppointment(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.approveAppointment(id));
    }

    @PostMapping("/api/admin/appointments/{id}/reject")
    public ResponseEntity<Appointment> rejectAppointment(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.rejectAppointment(id));
    }

    public static class CreateAppointmentRequest {
        private Long serviceItemId;
        private LocalDateTime dateTime;
        private String notes;

        // Getters and Setters
        public Long getServiceItemId() { return serviceItemId; }
        public void setServiceItemId(Long serviceItemId) { this.serviceItemId = serviceItemId; }

        public LocalDateTime getDateTime() { return dateTime; }
        public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

        public String getNotes() { return notes; }
        public void setNotes(String notes) { this.notes = notes; }
    }
}
