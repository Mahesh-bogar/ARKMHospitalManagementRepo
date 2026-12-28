package com.arkm.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddBillRequest {

	private BigDecimal consultationFee;
	
	private BigDecimal medicineFee;
	
	private BigDecimal totalFee;
	
	private String paymentStatus;
	
	private LocalDateTime billDate;
	
	private Integer appointmentId;
	
	private String paymentMethod;
	
	private String transactionId;
	
	private LocalDateTime paymentDate;
}