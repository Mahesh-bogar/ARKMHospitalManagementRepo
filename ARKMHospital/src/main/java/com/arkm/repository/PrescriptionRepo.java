package com.arkm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.arkm.entity.Prescription;

@Repository
public interface PrescriptionRepo extends JpaRepository<Prescription, Integer> {
	
}
