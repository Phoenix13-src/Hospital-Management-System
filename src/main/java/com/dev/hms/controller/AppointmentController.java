package com.dev.hms.controller;

import com.dev.hms.models.Appointment;
import com.dev.hms.service.AppointmentService;
import com.dev.hms.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/appointment")
public class AppointmentController {

    @Autowired
    AppointmentService appointmentService;
    WebhookService webhookService;

    @GetMapping("/getAllAppointments")
    public List<Appointment> getAllAppointments() {
        System.out.println("Fetching all appointments");
        return appointmentService.getAllAppointment();
    }

    @PostMapping("/createAppointment")
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        System.out.println("Creating a new appointment");
        Appointment appointmentEntity = appointmentService.createAppointment(appointment);

        //prepare the webhook payload
        Map<String, Object> payload = new HashMap<>();
        payload.put("appointmentId", appointment.getId());
        payload.put("patientId", appointment.getPatientId());
        payload.put("doctorId", appointment.getDoctorId());
        payload.put("appointmentDate", appointment.getDate());

        String webhookUrl = "http://localhost:8081/webhook";
        webhookService.sendWebhook(webhookUrl, payload);

        return appointmentEntity;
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
