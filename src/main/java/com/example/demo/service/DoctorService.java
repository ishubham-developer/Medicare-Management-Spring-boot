package com.example.demo.service;

import com.example.demo.models.Doctor;
import com.example.demo.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);
    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors() {
        try {
            logger.info("Fetching all doctors");
            return doctorRepository.findAll();
        } catch (Exception e) {
            logger.error("An error occurred while fetching all doctors", e);
            return List.of();
        }
    }

    public Doctor getDoctorById(Long id) {
        try {
            Optional<Doctor> doctor = doctorRepository.findById(id);
            return doctor.orElse(null);
        } catch (Exception e) {
            logger.error("An error occurred while fetching doctor with id {}", id, e);
            return null;
        }
    }

    public Doctor createDoctor(Doctor doctor) {
        try {
            return doctorRepository.save(doctor);
        } catch (Exception e) {
            logger.error("An error occurred while creating doctor", e);
            return null;
        }
    }

    public boolean deleteDoctor(Long id) {
        try {
            if (doctorRepository.existsById(id)) {
                doctorRepository.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception e) {
            logger.error("An error occurred while deleting doctor with id {}", id, e);
            return false;
        }
    }

    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        try {
            Optional<Doctor> existingDoctor = doctorRepository.findById(id);

            if (existingDoctor.isPresent()) {
                Doctor doctor = existingDoctor.get();
                doctor.setName(updatedDoctor.getName());
                doctor.setSpecality(updatedDoctor.getSpecality());
                return doctorRepository.save(doctor);
            }

            logger.warn("Doctor with id {} not found", id);
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while updating doctor with id {}", id, e);
            return null;
        }
    }
}
