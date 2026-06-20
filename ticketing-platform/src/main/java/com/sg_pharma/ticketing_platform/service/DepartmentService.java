package com.sg_pharma.ticketing_platform.service;

import com.sg_pharma.ticketing_platform.repository.DepartmentRepository;
import com.sg_pharma.ticketing_platform.entity.Department;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public Department createDepartment(
            Department department
    ) {
        return departmentRepository.save(department);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

}
