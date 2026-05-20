package com.alex.patient.service;

import com.alex.patient.entity.Patient;
import com.alex.patient.repository.PatientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Patient update(Patient newPatientData) {
        return patientRepository.save(newPatientData);
    }

    public void delete(Long id) {
        patientRepository.deleteById(id);
    }

    public Patient findById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    public List<Patient> searchByName(String query) {
        return patientRepository
                .findByLastNameContainingIgnoreCaseOrFirstNameContainingIgnoreCase(query, query);
    }
}