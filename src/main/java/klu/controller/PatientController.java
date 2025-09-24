package klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import klu.model.PatientManager;

@RestController
@RequestMapping("health")
@CrossOrigin("*")
public class PatientController {

    @Autowired
    PatientManager PM;

    @GetMapping("patients")
    public String test() {
        return PM.getPatients();
    }
}
