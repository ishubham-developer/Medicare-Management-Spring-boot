package com.example.demo.service;

import com.example.demo.models.Patient;
import com.example.demo.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getAllPatients() {
        try {
            logger.info("Fetching all patients");
            return patientRepository.findAll();
        } catch (Exception e) {
            logger.error("An error occurred while fetching patients", e);
            return List.of();
        }
    }

    public Patient getPatientById(Long id) {
        try {
            Optional<Patient> patient = patientRepository.findById(id);
            return patient.orElse(null);
        } catch (Exception e) {
            logger.error("An error occurred while fetching patient with id {}", id, e);
            return null;
        }
    }

    public Patient createPatient(Patient patient) {
        try {
            return patientRepository.save(patient);
        } catch (Exception e) {
            logger.error("An error occurred while creating patient", e);
            return null;
        }
    }

    public boolean deletePatient(Long id) {
        try {
            if (patientRepository.existsById(id)) {
                patientRepository.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception e) {
            logger.error("An error occurred while deleting patient with id {}", id, e);
            return false;
        }
    }

    public Patient updatePatient(Long id, Patient updatePatient) {
        try {
            Optional<Patient> existingPatient = patientRepository.findById(id);

            if (existingPatient.isPresent()) {
                Patient patient = existingPatient.get();
                patient.setName(updatePatient.getName());
                patient.setAge(updatePatient.getAge());
                patient.setGender(updatePatient.getGender());
                return patientRepository.save(patient);
            }

            logger.warn("Patient with id {} not found", id);
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while updating patient with id {}", id, e);
            return null;
        }
    }
}
