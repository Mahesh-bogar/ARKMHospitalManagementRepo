package com.arkm.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillDto {
	
    private Integer billId;
    
    private BigDecimal consultationFee;
    
    private BigDecimal medicineFee;
    
    private BigDecimal totalFee;
    
    private String paymentStatus;
    
    private LocalDate billDate;
    
    private Integer appointmentId;
    
    private String paymentMethod;
    
    private String transactionId;
    
    private LocalDateTime paymentDate;
}