package com.dev.hms.service;

import com.dev.hms.models.Doctor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class DoctorService {
    public List<Doctor> getAllDoctor() {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Doctor createDoctor(@RequestBody Doctor doctor) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Doctor getDoctorById(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Doctor updateDoctor(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public void deleteDoctor(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
    }
}
