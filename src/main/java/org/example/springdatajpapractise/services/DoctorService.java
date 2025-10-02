package org.example.springdatajpapractise.services;

import org.example.springdatajpapractise.entities.*;
import org.example.springdatajpapractise.models.PersonDetails;
import org.example.springdatajpapractise.repositories.DoctorRepository;
import org.example.springdatajpapractise.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.logging.Logger;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    private final Logger logger = Logger.getLogger(DoctorService.class.getName());

    @Autowired
    public DoctorService(DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Transactional
    public void addDoctorDetails() {
        var doctor = new Doctor("Dr.Kim Ji Hyun", Department.CONSULTANCY);
        var personDetails = new PersonDetails("9848032191", "Kim@gmail.com",
                "Dentist");
        personDetails.setAddress(new Address("123","seoul","seoul",
                "south korea","9090"));
        doctor.setPersonDetails(personDetails);
        Patient patient = this.patientRepository.findById(1L).get();
        doctor.setPatients(List.of(patient));
        this.doctorRepository.save(doctor);
        var doctor1 = new Doctor("Dr Nancy", Department.EMERGENCY);
        var personDetails1 = new PersonDetails("9848042191", "nancy@gmail.com",
                "Physician");
        personDetails1.setAddress(new Address("1234","seoul","seoul",
                "south korea","9090"));
        doctor1.setPersonDetails(personDetails1);
        Patient patient1 = this.patientRepository.findById(2L).get();
        doctor1.setPatients(List.of(patient1));
        this.doctorRepository.save(doctor1);
    }

    @Transactional(readOnly = true)
    public void fetchDoctorAndPatient() {
        var doctor = this.doctorRepository.findById(1L).get();
        System.out.println("Doctor: " + doctor);
        System.out.println("Doctor Details: " + doctor.getPersonDetails());
        System.out.println("Doctor Address: " + doctor.getPersonDetails().getAddress());

        System.out.println("Doctor's Patients: ");
        for(Patient patient : doctor.getPatients()) {
            System.out.println("Patient: " + patient);
            System.out.println("Patient's Details: " + patient.getPersonDetails());
            System.out.println("Patient's Address: " + patient.getPersonDetails().getAddress());

            System.out.println("Patient's Attendent: ");
            for(PatientAttendent patientAttendent: patient.getPatientAttendents()) {
                System.out.println("Patient Attendent: " +  patientAttendent);
                System.out.println("Patient Attendent Details: " + patientAttendent.getPersonDetails());
                System.out.println("Patient Attendent Address: " + patientAttendent.getPersonDetails().getAddress());
            }

            for(MedicalRecord medicalRecord: patient.getMedicalRecords()) {
                System.out.println("Patient Medical Record: " + medicalRecord);
                System.out.println("Medicines: ");
                for(Medicine medicine: medicalRecord.getMedicines()) {
                    System.out.println("Medicine Name: " + medicine.getName());
                }
            }
        }
    }
}
