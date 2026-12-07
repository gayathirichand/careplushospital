
package com.careplus.patient.dtos;

import java.time.LocalDate;

import com.careplus.patient.model.PatientProfile;
import com.careplus.patient.model.enums.Gender;
import com.careplus.patient.model.enums.PatientStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class PatientResponseDto {

	private Integer patientId;

	private String firstName;

	private String lastName;

	private LocalDate dateOfBirth;

	private Gender gender;

	private String phone;

	private String email;

	private PatientStatus status;
}
