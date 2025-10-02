package org.example.springdatajpapractise.controllers;

import org.example.springdatajpapractise.repositories.MedicalRecordRepository;
import org.example.springdatajpapractise.repositories.MedicineRepository;
import org.example.springdatajpapractise.services.DoctorService;
import org.example.springdatajpapractise.services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
public class PatientControllers {

    private final PatientService patientService;
    private final DoctorService doctorService;

    private final Logger logger = Logger.getLogger(PatientControllers.class.getName());

    @Autowired
    public PatientControllers(PatientService patientService, DoctorService doctorService) {
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    @GetMapping("/data")
    public void run() {
        logger.info("Inside run method");

        this.patientService.AddPatientPersonDetailsAndAddressData();
        this.patientService.FetchPatinentData();
        this.patientService.AddPatientAttendentDataandPatient();
        this.patientService.FetchPatientAttendentData();
        this.patientService.AddMedicalRecordAndMedicine();
        this.patientService.FetchMedicalRecordAndMedicine();
        this.patientService.FetchPatinentData1();
        this.doctorService.addDoctorDetails();
        this.doctorService.fetchDoctorAndPatient();
    }
}
