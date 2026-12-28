package com.arkm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.arkm.entity.Admin;

@Repository
public interface AdminRepo extends JpaRepository<Admin, Integer> {
	
	Optional<Admin> findByEmail(String email);

}
