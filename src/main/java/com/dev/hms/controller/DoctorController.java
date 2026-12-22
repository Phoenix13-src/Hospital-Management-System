package com.dev.hms.controller;

import com.dev.hms.models.Doctor;
import com.dev.hms.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctor")
public class DoctorController {

    @Autowired
    DoctorService doctorService;

    @GetMapping("/getAllDoctors")
    public List<Doctor> getAllDoctors() {
        System.out.println("Fetching all doctors");
        return doctorService.getAllDoctor();
    }

    @PostMapping("/createDoctor")
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        System.out.println("Creating a new doctor");
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        System.out.println("Fetching a doctor by id " + id);
        return doctorService.getDoctorById(id);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id) {
        System.out.println("Updating doctor by id " + id);
        return doctorService.updateDoctor(id);
    }

    @DeleteMapping
    public void deleteDoctor(@PathVariable Long id) {
        System.out.println("Doctor info is deleted for id " + id);
        doctorService.deleteDoctor(id);
    }
}
