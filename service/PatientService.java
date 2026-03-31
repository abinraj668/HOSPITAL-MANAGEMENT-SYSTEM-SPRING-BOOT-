package com.Hospital.hospital.service;



import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Hospital.hospital.model.Patient;
import com.Hospital.hospital.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repo;

    public void save(Patient p) {
        repo.save(p);
    }

    public List<Patient> getAll() {
        return repo.findAll();
    }

    public Patient getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}