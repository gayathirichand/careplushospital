package com.careplus.patient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.careplus.patient.config.PatientMapper;
import com.careplus.patient.dtos.PatientRequestDto;
import com.careplus.patient.dtos.PatientResponseDto;
import com.careplus.patient.exception.PatientAlreadyExistsException;
import com.careplus.patient.exception.PatientNotFoundException;
import com.careplus.patient.model.Patient;
import com.careplus.patient.model.enums.PatientStatus;
import com.careplus.patient.repository.IPatientRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientServiceImpl implements IPatientService {

	private final IPatientRepository patientRepository;
	private final PatientMapper mapper;

	@Override
	public PatientResponseDto addPatient(PatientRequestDto patientRequestDto) {
		if (patientRepository.existsByPhone(patientRequestDto. getPhone())) {
			throw new PatientAlreadyExistsException("Patient already registered with this mobile number");
		}
		if (patientRepository.existsByEmail(patientRequestDto.getEmail())) {
			throw new PatientAlreadyExistsException("Patient already registered with this Email");
		}
		Patient patient = mapper.toPatientEntity(patientRequestDto);
		patient.setStatus(PatientStatus.ACTIVE);
		
		System.out.println("First Name: " + patient.getFirstName());
		System.out.println("Last Name: " + patient.getLastName());
		System.out.println("Phone: " + patient.getPhone());
		System.out.println("Email: " + patient.getEmail());
		Patient savedPatient = patientRepository.save(patient);
		return mapper.toPatientResponseDto(savedPatient);
	}

	@Override
	public PatientResponseDto getById(Integer patientId) {
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new PatientNotFoundException("Patient ID does not exist"));

		return mapper.toPatientResponseDto(patient);
	}

	@Override
	public List<PatientResponseDto> getAllPatients() {
		List<Patient> patients = patientRepository.findAll();
		return patients.stream().map(patient -> mapper.toPatientResponseDto(patient)).toList();
	}

	@Override
	public PatientResponseDto updatePatient(Integer patientId, PatientRequestDto patientRequestDto) {
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new PatientNotFoundException("Patient ID does not exist"));

		patient.setFirstName(patientRequestDto.getFirstName());
		patient.setLastName(patientRequestDto.getLastName());
		patient.setDateOfBirth(patientRequestDto.getDateOfBirth());
		patient.setGender(patientRequestDto.getGender());
		patient.setPhone(patientRequestDto.getPhone());
		patient.setEmail(patientRequestDto.getEmail());
		Patient updatedPatient = patientRepository.save(patient);

		return mapper.toPatientResponseDto(updatedPatient);
	}

	@Override
	public void deletePatient(Integer patientId) {
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new PatientNotFoundException("Patient ID does not exist"));
		patientRepository.deleteById(patientId);
	}

}
