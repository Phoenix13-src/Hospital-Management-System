package com.dev.hms.service;

import com.dev.hms.models.Patients;
import com.dev.hms.repository.PatientRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;


@Slf4j
@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    public Page<Patients> getAllPatient(int page, int size) {
        try {
            System.out.println("Into the service layer");
            Pageable pageable = PageRequest.of(page, size);
            return patientRepository.findAll(pageable);
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
            log.error("An error occured which fetching all patients: {}", e.getMessage());
        }
        return null;
    }

    public Patients createPatient(@RequestBody Patients patient) {
        try {
            System.out.println("Into the service layer");
            patientRepository.save(patient);
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Patients getPatientById(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
            Optional<Patients> patients = patientRepository.findById(id);
            return patients.orElse(null);
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
            return null;
        }
    }

    public Patients updatePatient(@PathVariable Long id, Patients updatedPatient) {
        try {
            System.out.println("Into the service layer");
            Optional<Patients> existingPatient = patientRepository.findById(id);
            if(existingPatient.isPresent()){
                Patients p = existingPatient.get();
                p.setName(updatedPatient.getName());
                p.setAge(updatedPatient.getAge());
                p.setGender(updatedPatient.getGender());
                patientRepository.save(p);
            } else {
                log.error("Patient with ID {} not found", id);
            }
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public void deletePatient(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
            log.error("Deleting a Patient Details");
            patientRepository.deleteById(id);
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
    }
}
