package com.sg_pharma.ticketing_platform.repository;

import com.sg_pharma.ticketing_platform.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}