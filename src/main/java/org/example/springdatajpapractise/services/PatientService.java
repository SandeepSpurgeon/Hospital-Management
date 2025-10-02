package org.example.springdatajpapractise.services;

import org.example.springdatajpapractise.entities.*;
import org.example.springdatajpapractise.models.PersonDetails;
import org.example.springdatajpapractise.repositories.MedicalRecordRepository;
import org.example.springdatajpapractise.repositories.MedicineRepository;
import org.example.springdatajpapractise.repositories.PatientRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final MedicineRepository medicineRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    private final Logger logger = Logger.getLogger(PatientService.class.getName());

    @Autowired
    public PatientService(PatientRepository patientRepository, MedicineRepository medicineRepository, MedicalRecordRepository medicalRecordRepository) {
        this.patientRepository = patientRepository;
        this.medicineRepository = medicineRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    @Transactional
    public void AddPatientPersonDetailsAndAddressData() {
        logger.info("Adding Patient Data");

        var patient = new Patient();
        patient.setFullName("Jisoo");
        /*var personDetails2 = new PersonDetails("98480329195", "jisoo@gmail.com",
                "Musical Band - Visual");*/
        // above code, will throw jpa constraint because length is > 10 and it only works
        // for string values for other types say int, long etc it simply ignore
        var personDetails = new PersonDetails("9848032919", "jisoo@gmail.com",
                "Musical Band - Visual");
        patient.setPersonDetails(personDetails);
        var address1 = new Address("1-231", "seoul","gangam",
                "south korea","123");
        personDetails.setAddress(address1);

        var patient1 = new Patient();
        patient1.setFullName("Jennie");
        var personDetails1 = new PersonDetails("8347198788", "jennie@gmail.com",
                "Musical Band - Rapper");
        patient1.setPersonDetails(personDetails1);
        var address2 = new Address("1-232", "pengon","gangam",
                "south korea","231");
        personDetails1.setAddress(address2);

        this.patientRepository.saveAll(List.of(patient, patient1));
    }

    @Transactional(readOnly = true)
    public void FetchPatinentData() {
        logger.info("Fetching Patient Data");

        Patient patient = this.patientRepository.findById(1L).get();
        System.out.println("patient: " + patient);
        System.out.println("Personal Details: " + patient.getPersonDetails());
        System.out.println("Address: " +  patient.getPersonDetails().getAddress());
    }

    @Transactional
    public void AddPatientAttendentDataandPatient() {
        logger.info("Adding Patient Attendent Data");

        var patientAttendent = new PatientAttendent("Rosie");
        var address = new Address("321","Sydney", "Sydeny", "Australia",
                "1234");
        var personDetails = new PersonDetails("9848032917", "rosie@gmail.com",
                "Musical Band - Vocal");
        personDetails.setAddress(address);
        patientAttendent.setPersonDetails(personDetails);
        Patient patient = this.patientRepository.findById(1L).get();
        patient.setPatientAttendents(List.of(patientAttendent));

        var patientAttendent1 = new PatientAttendent("Lisa");
        var address1 = new Address("666", "Thai", "ThaiThai",
                "Thailand", "45454");
        var personDetails1 = new PersonDetails("9848037919", "Lisa@gmail.com",
                "Musical Band - Dancer");
        personDetails1.setAddress(address1);
        patientAttendent1.setPersonDetails(personDetails1);
        Patient patient1 = this.patientRepository.findById(2L).get();
        patient1.setPatientAttendents(List.of(patientAttendent1));
        patient.setPatientAttendents(List.of(patientAttendent1));

    }

    @Transactional(readOnly = true)
    public void FetchPatientAttendentData() {
        logger.info("Fetching Patient Attendent Data");

        Patient patient = this.patientRepository.findById(1L).get();
        System.out.println("patient: " + patient);
        System.out.println("Personal Details: " + patient.getPersonDetails());
        System.out.println("Address: " +  patient.getPersonDetails().getAddress());

        for(PatientAttendent patientAttendent : patient.getPatientAttendents()) {
            System.out.println("Patient Attendent: " + patientAttendent);
            System.out.println("Patient Attendent details: " + patientAttendent.getPersonDetails());
            System.out.println("Patient Attendent details Address " + patientAttendent.getPersonDetails().getAddress());
        }

        Patient patient1 = this.patientRepository.findById(2L).get();
        System.out.println("patient: " + patient1);
        System.out.println("Personal Details: " + patient1.getPersonDetails());
        System.out.println("Address: " +  patient1.getPersonDetails().getAddress());

        for(PatientAttendent patientAttendent : patient1.getPatientAttendents()) {
            System.out.println("Patient Attendent: " + patientAttendent);
            System.out.println("Patient Attendent details: " + patientAttendent.getPersonDetails());
            System.out.println("Patient Attendent details Address " + patientAttendent.getPersonDetails().getAddress());
        }
    }

    @Transactional
    public void AddMedicalRecordAndMedicine() {
        logger.info("Adding Medicine Record and Medicine Data");

        var medicalRecord = new MedicalRecord("Flu Prescription");
        var medicalRecord1 = new MedicalRecord("Pain Relief Prescription");

        this.medicalRecordRepository.saveAll(List.of(medicalRecord, medicalRecord1));

        var para = new Medicine("Paracetamol", LocalDateTime.now());
        var ibu = new Medicine("Ibuprofen", LocalDateTime.now());
        var amox  = new Medicine("Amoxicillin", LocalDateTime.now());

        this.medicineRepository.saveAll(List.of(para, ibu, amox));

        medicalRecord.setMedicines(List.of(para, amox));
        medicalRecord1.setMedicines(List.of(para, ibu));
    }

    @Transactional
    public void FetchMedicalRecordAndMedicine() {
        MedicalRecord medicalRecord = this.medicalRecordRepository.findById(1L).get();
        System.out.println("medicical record: "  + medicalRecord);
        System.out.println("medicines: " + medicalRecord.getMedicines());
        Patient patient = this.patientRepository.findById(1L).get();
        patient.setMedicalRecords(List.of(medicalRecord));
    }

    @Transactional(readOnly = true)
    public void FetchPatinentData1() {
        Patient patient = this.patientRepository.findById(1L).get();
        System.out.println("patient: " + patient);
        System.out.println("Patient Details: " + patient.getPersonDetails());
        System.out.println("Patient Address: " + patient.getPersonDetails().getAddress());
        System.out.println("Patient - Attendent Details: ");
        for(PatientAttendent patientAttendent : patient.getPatientAttendents()) {
            System.out.println("Patient Attendent: " + patientAttendent);
            System.out.println("Patient Attendent Details: " +  patientAttendent.getPersonDetails());
            System.out.println("Patient Attendent Address:" + patientAttendent.getPersonDetails().getAddress());
        }

        System.out.println("Patient - Medical records: ");
        for(MedicalRecord medicalRecord : patient.getMedicalRecords()) {
            System.out.println("Patient Medical Record: " + medicalRecord);
            System.out.println("Patient Medicines " +  medicalRecord.getMedicines());
        }
    }
}
