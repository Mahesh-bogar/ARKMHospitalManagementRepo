package com.arkm.entity;

import java.util.List;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "doctor")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer doctorId;

    @ManyToOne
    @JoinColumn(name = "a_id")
    private Admin admin;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    private Long phone;

    @Column(unique = true)
    private String dEmail;

    private String password;

    private String image;

    private String dName;

    private String status;

    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments;
}