package com.sg_pharma.ticketing_platform.controller;

import com.sg_pharma.ticketing_platform.entity.Department;
import com.sg_pharma.ticketing_platform.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping
    public Department createDepartment(
            @RequestBody Department department
    ) {
        return departmentService.createDepartment(department);
    }

    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }
}
