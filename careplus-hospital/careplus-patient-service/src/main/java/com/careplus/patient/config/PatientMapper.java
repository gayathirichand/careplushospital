
package com.careplus.patient.config;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.careplus.patient.dtos.PatientProfileRequestDto;
import com.careplus.patient.dtos.PatientProfileResponseDto;
import com.careplus.patient.dtos.PatientRequestDto;
import com.careplus.patient.dtos.PatientResponseDto;
import com.careplus.patient.model.Patient;
import com.careplus.patient.model.PatientProfile;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PatientMapper {

	private final ModelMapper mapper;

	public Patient toPatientEntity(PatientRequestDto patientRequestDto) {

		return mapper.map(patientRequestDto, Patient.class);
	}

	public PatientResponseDto toPatientResponseDto(Patient patient) {

		return mapper.map(patient, PatientResponseDto.class);
	}

	public PatientProfile toProfileEntity(PatientProfileRequestDto profileRequestDto) {

		return mapper.map(profileRequestDto, PatientProfile.class);
	}

	public PatientProfileResponseDto toProfileResponseDto(PatientProfile profile) {

		return mapper.map(profile, PatientProfileResponseDto.class);
	}

	/*
	 * public Patient toPatientEntity(PatientRequestDto dto) {
	 * 
	 * Patient patient = new Patient();
	 * 
	 * patient.setFirstName(dto.firstName()); patient.setLastName(dto.lastName());
	 * patient.setPhone(dto.phone()); patient.setEmail(dto.email());
	 * patient.setDateOfBirth(dto.dateOfBirth()); patient.setGender(dto.gender());
	 * 
	 * return patient; }
	 * 
	 * public PatientResponseDto toPatientResponseDto(Patient patient) {
	 * 
	 * return new PatientResponseDto(patient.getPatientId(), patient.getFirstName(),
	 * patient.getLastName(), patient.getDateOfBirth(), patient.getGender(),
	 * patient.getPhone(), patient.getEmail(), patient.getStatus()); }
	 * 
	 * public PatientProfile toProfileEntity(PatientProfileRequestDto dto) {
	 * 
	 * PatientProfile profile = new PatientProfile();
	 * 
	 * profile.setAddress(dto.address());
	 * profile.setEmergencyContactName(dto.emergencyContactName());
	 * profile.setEmergencyContactPhone(dto.emergencyContactPhone());
	 * profile.setBloodGroup(dto.bloodGroup());
	 * 
	 * return profile; }
	 * 
	 * public PatientProfileResponseDto toProfileResponseDto(PatientProfile profile)
	 * {
	 * 
	 * return new PatientProfileResponseDto(profile.getPatient().getPatientId(),
	 * profile.getProfileId(), profile.getAddress(),
	 * profile.getEmergencyContactName(), profile.getEmergencyContactPhone(),
	 * profile.getBloodGroup()); }
	 */
}
