package org.example.springdatajpapractise.entities;

import jakarta.persistence.*;
import org.example.springdatajpapractise.models.PersonDetails;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patient", schema = "public",
uniqueConstraints = {@UniqueConstraint(name = "uk_patient_id", columnNames = "patient_id")},
indexes = { @Index(name = "idx_patient_id", columnList = "patient_id")})
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "patient_id")
    private Long id;

    @Column(name = "fullName")
    private String fullName;

    @Embedded
    private PersonDetails personDetails;

    // in onetomany and manytoone relationship always manytoone is the owning side because
    // if patient is the owning side then patient need to store more than one value in patientattendent
    // column which is anti pattren
    @OneToMany(mappedBy = "patient", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private List<PatientAttendent> patientAttendents;

    @OneToMany(mappedBy = "patient", fetch = FetchType.LAZY)
    private List<MedicalRecord> medicalRecords;

    @ManyToMany(mappedBy = "patients")
    private List<Doctor> doctors;


    public Patient() {

    }

    public Patient(String fullName) {
        this.fullName = fullName;
    }


    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public PersonDetails getPersonDetails() {
        return personDetails;
    }

    public void setPersonDetails(PersonDetails personDetails) {
        this.personDetails = personDetails;
    }

    public List<PatientAttendent> getPatientAttendents() {
        return patientAttendents;
    }

    public void setPatientAttendents(List<PatientAttendent> patientAttendents) {
        if(this.patientAttendents == null) {
            this.patientAttendents = new ArrayList<>();
        }

        for(PatientAttendent patientAttendent: patientAttendents) {
            patientAttendent.setPatient(this);
        }

        this.patientAttendents.addAll(patientAttendents);
    }

    public List<MedicalRecord> getMedicalRecords() {
        return medicalRecords;
    }

    public void setMedicalRecords(List<MedicalRecord> medicalRecords) {
        if(this.medicalRecords == null) {
            this.medicalRecords = new ArrayList<>();
        }

        for(MedicalRecord medicalRecord: medicalRecords) {
            medicalRecord.setPatient(this);
        }

        this.medicalRecords.addAll(medicalRecords);
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public void setDoctors(List<Doctor> doctors) {
        this.doctors = doctors;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                '}';
    }
}
