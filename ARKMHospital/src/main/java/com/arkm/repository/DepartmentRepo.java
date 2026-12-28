package com.arkm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.arkm.entity.Department;

@Repository
public interface DepartmentRepo extends JpaRepository<Department, Integer> {
	
}
