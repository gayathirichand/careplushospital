package com.careplus.patient.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.careplus.patient.dtos.PatientRequestDto;
import com.careplus.patient.dtos.PatientResponseDto;
import com.careplus.patient.service.IPatientService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/patient-service/v1")
@RequiredArgsConstructor
public class PatientController {

	private final IPatientService patientService;
	
	
   //http://localhost:8082/patient-service/v1/patients
	@PostMapping("/patients")
	@ResponseStatus(HttpStatus.CREATED)
	PatientResponseDto addPatient(@Valid @RequestBody PatientRequestDto patientRequestDto) {
		return patientService.addPatient(patientRequestDto);
	}

	//http://localhost:8082/patient-service/v1/patients/1
	@GetMapping("/patients/{patientId}")
	PatientResponseDto getById(@PathVariable Integer patientId) {
		return patientService.getById(patientId);
	}
	
	//http://localhost:8082/patient-service/v1/patients
	@GetMapping("/patients")
	List<PatientResponseDto> getAllPatients() {
		return patientService.getAllPatients();
	}

	//http://localhost:8082/patient-service/v1/patients/1
	@PutMapping("/patients/{patientId}")
	PatientResponseDto updatePatient(@PathVariable Integer patientId, @Valid  @RequestBody PatientRequestDto patientRequestDto) {
		return patientService.updatePatient(patientId, patientRequestDto);
	}

	//http://localhost:8082/patient-service/v1/patients/1
	@DeleteMapping("/patients/{patientId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	void deletePatient(@PathVariable Integer patientId) {
		patientService.deletePatient(patientId);
	}

}
