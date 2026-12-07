package com.careplus.patient.dtos;

import java.time.LocalDate;

import com.careplus.patient.model.PatientProfile;
import com.careplus.patient.model.enums.Gender;
import com.careplus.patient.model.enums.PatientStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
public class PatientProfileRequestDto {

	@NotBlank(message = "Address is required")
	@Size(max = 200, message = "Address cannot exceed 200 characters")
	private String address;

	@NotBlank(message = "Emergency contact name is required")
	@Size(max = 100, message = "Name cannot exceed 100 characters")
	private String emergencyContactName;

	@NotBlank(message = "Emergency contact phone is required")
	@Pattern(regexp = "^[0-9]{10}$", message = "Please enter a valid 10-digit phone number")
	private String emergencyContactPhone;

	@NotBlank(message = "Blood group is required")
	@Pattern(regexp = "^(A|B|AB|O)[+-]$", message = "Invalid blood group")
	private String bloodGroup;
}