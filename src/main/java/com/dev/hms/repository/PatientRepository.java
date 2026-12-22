package com.dev.hms.repository;

import com.dev.hms.models.Patients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patients, Long> {
    List<Patients> id(Long id);
}
