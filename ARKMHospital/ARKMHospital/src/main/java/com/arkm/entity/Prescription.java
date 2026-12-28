package com.arkm.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "prescription")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pre_id")
    private Integer prescriptionId;

    private String disease;

    private String careInst;

    private String medicines;

    private LocalDateTime preDate;

    @ManyToOne
    @JoinColumn(name = "app_id")
    private Appointment appointment;
}