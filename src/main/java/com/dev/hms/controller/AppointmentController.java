package com.dev.hms.controller;

import com.dev.hms.models.Appointment;
import com.dev.hms.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointment")
public class AppointmentController {

    @Autowired
    AppointmentService appointmentService;

    @GetMapping("/getAllAppointments")
    public List<Appointment> getAllAppointments() {
        System.out.println("Fetching all appointments");
        return appointmentService.getAllAppointment();
    }

    @PostMapping("/createAppointment")
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        System.out.println("Creating a new appointment");
        return appointmentService.createAppointment(appointment);
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        System.out.println("Fetching an Appointment by id " + id);
        return appointmentService.getAppointmentById(id);
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id) {
        System.out.println("Updating Appointment by id " + id);
        return appointmentService.updateAppointment(id);
    }

    @DeleteMapping
    public void deleteAppointment(@PathVariable Long id) {
        System.out.println("Appointment info is deleted for id " + id);
        appointmentService.deleteAppointment(id);
    }
}
