package com.example.salon.appointment;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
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

    @GetMapping("/my")
    public List<Appointment> getMyAppointments(Authentication authentication) {

        String username = authentication.getName();

        return appointmentService.getUserAppointments(username);
    }

    @PostMapping("/appointments")
    public ResponseEntity<Appointment> createAppointment(
            @RequestBody CreateAppointmentRequest request) {

        try {

            Appointment appointment =
                    appointmentService.createAppointment(
                            "user",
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
    public ResponseEntity<List<Appointment>> getUserAppointments(
            @PathVariable String username) {

        try {

            List<Appointment> appointments =
                    appointmentService.getUserAppointments(username);

            return ResponseEntity.ok(appointments);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<Appointment>> getAllAppointments() {

        try {

            List<Appointment> appointments =
                    appointmentService.getAllAppointments();

            return ResponseEntity.ok(appointments);

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/appointments/{id}/cancel")
    public ResponseEntity<Appointment> cancelAppointment(
            @PathVariable Long id) {

        try {

            Appointment appointment =
                    appointmentService.rejectAppointment(id);

            return ResponseEntity.ok(appointment);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/appointments/{id}/approve")
    public ResponseEntity<Appointment> approveAppointment(
            @PathVariable Long id) {

        try {

            Appointment appointment =
                    appointmentService.approveAppointment(id);

            return ResponseEntity.ok(appointment);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/appointments/{id}/reject")
    public ResponseEntity<Appointment> rejectAppointment(
            @PathVariable Long id) {

        try {

            Appointment appointment =
                    appointmentService.rejectAppointment(id);

            return ResponseEntity.ok(appointment);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/appointments/{id}")
    public ResponseEntity<String> deleteAppointment(
            @PathVariable Long id) {

        try {

            appointmentService.deleteAppointment(id);

            return ResponseEntity.ok(
                    "Appointment deleted successfully"
            );

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    public static class CreateAppointmentRequest {

        private Long serviceItemId;
        private LocalDateTime dateTime;
        private String notes;

        public CreateAppointmentRequest() {
        }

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