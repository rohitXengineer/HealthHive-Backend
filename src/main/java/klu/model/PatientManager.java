package klu.model;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.google.gson.GsonBuilder;
import klu.repo.PatientRepo;

@Service
public class PatientManager {

    @Autowired
    PatientRepo PR;

    public String getPatients() {
        List<Patient> patients = PR.findAll();
        return new GsonBuilder().create().toJson(patients);
    }
}
