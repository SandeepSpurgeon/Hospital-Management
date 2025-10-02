package org.example.springdatajpapractise.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "medicine",  uniqueConstraints = @UniqueConstraint(columnNames = "name"))
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "medicine_id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "expiry_date")
    private LocalDateTime expiryDate;

    @ManyToMany(mappedBy = "medicines")
    private List<MedicalRecord> medicalRecords;


    public Medicine() {
    }

    public Medicine(String name, LocalDateTime expiryDate) {
        this.name = name;
        this.expiryDate = expiryDate;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDateTime expiryDate) {
        this.expiryDate = expiryDate;
    }

    public List<MedicalRecord> getMedicalRecords() {
        return medicalRecords;
    }

    public void setMedicalRecords(List<MedicalRecord> medicalRecords) {
        this.medicalRecords = medicalRecords;
    }


    @Override
    public String toString() {
        return "Medicine{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", expiryDate=" + expiryDate +
                '}';
    }
}

