package com.example.salon.appointment;

import com.example.salon.service.ServiceItemRepository;
import com.example.salon.user.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final ServiceItemRepository serviceItemRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, UserRepository userRepository, ServiceItemRepository serviceItemRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
        this.serviceItemRepository = serviceItemRepository;
    }

    public Appointment createAppointment(String username, Long serviceItemId,
                                         LocalDateTime dateTime, String notes) {
        var user = userRepository.findByUsername(username).orElseThrow();
        var serviceItem = serviceItemRepository.findById(serviceItemId).orElseThrow();

        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setServiceItem(serviceItem);
        appointment.setDateTime(dateTime);
        appointment.setStatus(AppointmentStatus.PENDING);
        appointment.setNotes(notes);

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getUserAppointments(String username) {
        return appointmentRepository.findByUserUsername(username);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment approveAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow();
        appointment.setStatus(AppointmentStatus.APPROVED);
        return appointmentRepository.save(appointment);
    }

    public Appointment rejectAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow();
        appointment.setStatus(AppointmentStatus.REJECTED);
        return appointmentRepository.save(appointment);
    }
}
