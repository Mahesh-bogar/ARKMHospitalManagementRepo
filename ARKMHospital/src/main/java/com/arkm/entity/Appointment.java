package com.arkm.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "appointment")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "app_id")
	private Integer appointmentId;

	private LocalDate appDate;

	private LocalTime appTime;

	private String status;

	@ManyToOne
	@JoinColumn(name = "p_id")
	private Patient patient;

	@ManyToOne
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;

	@OneToMany(mappedBy = "appointment")
	private List<Bill> bills;

	@OneToMany(mappedBy = "appointment")
	private List<Prescription> prescriptions;
}