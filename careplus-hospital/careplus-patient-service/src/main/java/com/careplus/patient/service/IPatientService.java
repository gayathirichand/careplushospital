
package com.careplus.patient.service;

import java.util.List;

import com.careplus.patient.dtos.PatientRequestDto;
import com.careplus.patient.dtos.PatientResponseDto;

public interface IPatientService {

    PatientResponseDto addPatient( PatientRequestDto patientRequestDto);

    PatientResponseDto getById(Integer patientId);

    List<PatientResponseDto> getAllPatients();

    PatientResponseDto updatePatient(Integer patientId,PatientRequestDto patientRequestDto);

    void deletePatient(Integer patientId);
}





