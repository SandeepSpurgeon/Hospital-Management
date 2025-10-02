package org.example.springdatajpapractise.entities;

import jakarta.persistence.*;
import org.example.springdatajpapractise.models.PersonDetails;

@Entity
@Table(name = "patient_attendent", uniqueConstraints = {
        @UniqueConstraint(name = "uk_patent_attendent_id", columnNames = "patient_attendent_id")
})
public class PatientAttendent {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "patient_attendent_id")
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    @Embedded
    private PersonDetails  personDetails;

    @ManyToOne
    @JoinColumn(name = "patient")
    private Patient patient;


    public PatientAttendent() {
    }

    public PatientAttendent(String fullName) {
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

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }


    @Override
    public String toString() {
        return "PatientAttendent{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                '}';
    }
}
