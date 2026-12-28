
package com.arkm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.arkm.entity.Patient;

@Repository
public interface PatientRepo extends JpaRepository<Patient, Integer> {

    @Query("SELECT p FROM Patient p WHERE p.pEmail = :pEmail")
    Optional<Patient> findByPEmail(@Param("pEmail") String pEmail);

}
