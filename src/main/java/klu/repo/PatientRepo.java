package klu.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import klu.model.Patient;

public interface PatientRepo extends JpaRepository<Patient, Integer> {
	
	
	
}
