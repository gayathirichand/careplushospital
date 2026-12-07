package com.careplus.patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careplus.patient.model.Patient;

public interface IPatientRepository extends JpaRepository<Patient, Integer > {
	

    boolean existsByPhone(String phone);

     boolean existsByEmail(String email);
}
