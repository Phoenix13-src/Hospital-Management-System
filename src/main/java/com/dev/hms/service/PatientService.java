package com.dev.hms.service;

import com.dev.hms.models.Patients;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class PatientService {
    public List<Patients> getAllPatient() {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Patients createPatient(@RequestBody Patients patient) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Patients getPatientById(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Patients updatePatient(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }
    public void deletePatient(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
    }
}
