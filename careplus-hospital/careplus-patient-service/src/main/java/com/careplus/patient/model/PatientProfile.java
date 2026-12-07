
package com.careplus.patient.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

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
@Table(name = "patient_profiles")
public class PatientProfile {

    @Id
    @GeneratedValue(generator = "patientProf_gen", strategy = GenerationType.AUTO)
    @SequenceGenerator(name = "patientProf_gen",sequenceName = "patientProf_seq",initialValue = 1,allocationSize = 1)
    private Integer  profileId;

    @Column(length = 200)
    private String address;

    @Column(length = 100)
    private String emergencyContactName;

    @Column(length = 10)
    private String emergencyContactPhone;
    @Column(length = 15)
    private String bloodGroup;

    // One profile belongs to one patient
    @OneToOne()
    @JoinColumn(
        name = "patient_id",
        nullable = false,
        unique = true
    )
    @ToString.Exclude
    private Patient patient;
}
