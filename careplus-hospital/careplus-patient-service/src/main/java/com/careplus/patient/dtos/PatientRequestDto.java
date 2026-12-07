
package com.careplus.patient.dtos;

import java.time.LocalDate;

import com.careplus.patient.model.PatientProfile;
import com.careplus.patient.model.enums.Gender;
import com.careplus.patient.model.enums.PatientStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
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
public class PatientRequestDto {

	@NotBlank(message = "{patient.firstname.notblank}")
	@Size(max = 50, message = "{patient.firstname.size}")
	private String firstName;

	@NotBlank(message = "{patient.lastname.notblank}")
	@Size(max = 50, message = "{patient.lastname.size}")
	private String lastName;

	@NotBlank(message = "{patient.phone.notblank}")
	@Pattern(regexp = "^[0-9]{10}$", message = "{patient.phone.pattern}")
	private String phone;

	@NotBlank(message = "{patient.email.notblank}")
	@Email(message = "{patient.email.invalid}")
	private String email;

	@NotNull(message = "{patient.dob.required}")
	@Past(message = "{patient.dob.past}")
	private LocalDate dateOfBirth;

	@NotNull(message = "{patient.gender.required}")
	private Gender gender;
}
