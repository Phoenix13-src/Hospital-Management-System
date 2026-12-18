package com.dev.hms.controller;

import com.dev.hms.models.Patients;
import com.dev.hms.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    @Autowired
    PatientService patientService;

    @GetMapping("/getAllPatients")
    public List<Patients> getAllPatients() {
        System.out.println("Fetching all patients");
        return patientService.getAllPatient();
    }

    @PostMapping("/createPatient")
    public Patients createPatient(@RequestBody Patients patients) {
        System.out.println("Creating a new patient");
        return patientService.createPatient(patients);
    }

    @GetMapping("/{id}")
    public Patients getPatientsById(@PathVariable Long id) {
        System.out.println("Fetching a patient by id " + id);
        return patientService.getPatientById(id);
    }

    @PutMapping("/{id}")
    public Patients updatePatient(@PathVariable Long id) {
        System.out.println("Updating patient by id " + id);
        return patientService.updatePatient(id);
    }

    @DeleteMapping
    public void deletePatient(@PathVariable Long id) {
        System.out.println("Patient info is deleted for id " + id);
        patientService.deletePatient(id);
    }
}
