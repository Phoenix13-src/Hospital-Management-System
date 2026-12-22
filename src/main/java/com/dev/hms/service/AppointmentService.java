package com.dev.hms.service;

import com.dev.hms.models.Appointment;
import com.dev.hms.models.Bill;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class AppointmentService {

    public List<Appointment> getAllAppointment() {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Appointment createAppointment(@RequestBody Appointment appointment) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Appointment getAppointmentById(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Appointment updateAppointment(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }
    public void deleteAppointment(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
    }
}
