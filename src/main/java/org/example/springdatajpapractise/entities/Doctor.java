package org.example.springdatajpapractise.entities;

import jakarta.persistence.*;
import org.example.springdatajpapractise.models.PersonDetails;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "doctor", schema = "public", uniqueConstraints = {
        @UniqueConstraint(name = "uk_doctor_id", columnNames = "doctor_id")
}, indexes = {
    @Index(name = "idx_doctor_id", columnList = "doctor_id")
})
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "doctor_id")
    private Long id;

    @Embedded
    private PersonDetails personDetails;

    @Column(name = "full_name")
    private String fullName;

    @Enumerated(EnumType.STRING)
    private Department department;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            joinColumns = @JoinColumn(name = "doctor"),
            inverseJoinColumns = @JoinColumn(name = "patient")

    )
    private List<Patient> patients;


    public Doctor() {
    }

    public Doctor(String fullName, Department department) {
        this.fullName = fullName;
        this.department = department;
    }


    public Long getId() {
        return id;
    }

    public PersonDetails getPersonDetails() {
        return personDetails;
    }

    public void setPersonDetails(PersonDetails personDetails) {
        this.personDetails = personDetails;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void setPatients(List<Patient> patients) {
        if(this.patients == null) {
            this.patients = new ArrayList<>();
        }

        for(Patient patient : patients) {
            patient.setDoctors(List.of(this));
        }

        this.patients.addAll(patients);
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", department=" + department +
                '}';
    }
}
