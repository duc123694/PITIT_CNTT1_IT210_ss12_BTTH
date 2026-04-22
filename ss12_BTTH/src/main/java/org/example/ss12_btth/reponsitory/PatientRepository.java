package org.example.ss12_btth.reponsitory;

import org.example.ss12_btth.model.Patient;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PatientRepository {
    private static List<Patient> patients = new ArrayList<>();

    static {
        patients.add(new Patient("BN-001", "Nguyễn Văn A", LocalDate.of(1990, 1, 1), "0987654321", "Hà Nội", "Sốt xuất huyết", LocalDate.now()));
    }

    public List<Patient> findAll() {
        return patients;
    }

    public void save(Patient patient) {
        patients.add(patient);
    }
}
