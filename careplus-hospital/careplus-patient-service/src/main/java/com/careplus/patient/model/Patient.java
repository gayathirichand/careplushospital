
package com.careplus.patient.model;

import java.time.LocalDate;

import com.careplus.patient.model.enums.Gender;
import com.careplus.patient.model.enums.PatientStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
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
@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(generator = "patient_gen", strategy = GenerationType.IDENTITY)
    @SequenceGenerator(name = "patient_gen",sequenceName = "patient_seq",initialValue = 1,allocationSize = 1)
    private Integer  patientId;

    @Column(nullable = false, length = 50)
    private String firstName;

    @Column(nullable = false, length = 50)
    private String lastName;

    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)	
    private Gender gender;

    @Column(nullable = false, unique = true, length = 10)
    private String phone;

    @Column(unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PatientStatus status;

    // One patient has one profile
    @OneToOne( mappedBy = "patient",cascade = CascadeType.ALL)
    @ToString.Exclude
    private PatientProfile profile;
}
