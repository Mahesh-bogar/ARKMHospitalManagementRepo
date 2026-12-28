package com.arkm.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bill")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bill {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "b_id")
	private Integer billId;

	private BigDecimal consultationFee;

	private BigDecimal medicineFee;

	private BigDecimal totalFee;

	private String paymentStatus;

	@Column(name = "b_date")
	private LocalDateTime billDate;

	@ManyToOne
	@JoinColumn(name = "app_id")
	private Appointment appointment;

	private String paymentMethod;

	private String transactionId;

	private LocalDateTime paymentDate;
}