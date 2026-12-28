package com.arkm.entity;

import java.util.List;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "patient")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "p_id")
    private Integer patientId;

    private String pName;

    private Integer age;

    private String gender;

    private Long pPhone;

    @Column(unique = true)
    private String pEmail;

    private String address;

    private String password;

    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointments;
}