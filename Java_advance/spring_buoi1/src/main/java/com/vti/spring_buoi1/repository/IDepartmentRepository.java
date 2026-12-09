package com.vti.spring_buoi1.repository;

import com.vti.spring_buoi1.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDepartmentRepository extends JpaRepository<Department, Integer> {

    Department findByNameContains(String name);
}
