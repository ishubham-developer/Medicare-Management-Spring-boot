package com.example.demo.service;

import com.example.demo.models.Appointment;
import com.example.demo.repository.AppointmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);
    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<Appointment> getAllAppointments() {
        try {
            logger.info("Fetching all appointments");
            return appointmentRepository.findAll();
        } catch (Exception e) {
            logger.error("An error occurred while fetching all appointments", e);
            return List.of();
        }
    }

    public Appointment getAppointmentById(Long id) {
        try {
            Optional<Appointment> appointment = appointmentRepository.findById(id);
            return appointment.orElse(null);
        } catch (Exception e) {
            logger.error("An error occurred while fetching appointment with id {}", id, e);
            return null;
        }
    }

    public Appointment createAppointment(Appointment appointment) {
        try {
            return appointmentRepository.save(appointment);
        } catch (Exception e) {
            logger.error("An error occurred while creating appointment", e);
            return null;
        }
    }

    public boolean deleteAppointment(Long id) {
        try {
            if (appointmentRepository.existsById(id)) {
                appointmentRepository.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception e) {
            logger.error("An error occurred while deleting appointment with id {}", id, e);
            return false;
        }
    }

    public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
        try {
            Optional<Appointment> existingAppointment = appointmentRepository.findById(id);

            if (existingAppointment.isPresent()) {
                Appointment appointment = existingAppointment.get();
                appointment.setPatienrId(updatedAppointment.getPatienrId());
                appointment.setDoctorId(updatedAppointment.getDoctorId());
                appointment.setDate(updatedAppointment.getDate());
                return appointmentRepository.save(appointment);
            }

            logger.warn("Appointment with id {} not found", id);
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while updating appointment with id {}", id, e);
            return null;
        }
    }
}
