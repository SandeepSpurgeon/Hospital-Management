package org.example.springdatajpapractise.repositories;

import org.example.springdatajpapractise.entities.PatientAttendent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientAttendentRepository extends JpaRepository<PatientAttendent, Long> {
}
