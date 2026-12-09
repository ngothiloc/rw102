package com.vti.spring_buoi1.service;

import com.vti.spring_buoi1.entity.Department;

import java.util.List;

public interface IDepartmentService {
    List<Department> findAll();

    Department findById(Integer id);

    Department findByName(String name);

    void DeleteById(Integer id);

    void create(Department department);

    void update(Integer id, Department departmentUpdate);
}
