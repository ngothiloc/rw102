package com.vti.spring_buoi1.service.impl;

import com.vti.spring_buoi1.entity.Department;
import com.vti.spring_buoi1.repository.IDepartmentRepository;
import com.vti.spring_buoi1.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements IDepartmentService {

    @Autowired
    private IDepartmentRepository departmentRepository;

    @Override
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Department findById(Integer id) {
        return departmentRepository.findById(id).get();
    }

    @Override
    public Department findByName(String name) {
        return departmentRepository.findByNameContains(name);
    }

    @Override
    public void DeleteById(Integer id) {
        departmentRepository.deleteById(id);
    }

    @Override
    public void create(Department department) {
        departmentRepository.save(department);
    }

    @Override
    public void update(Integer id, Department departmentUpdate) {
        if (departmentRepository.existsById(id)){
            Department department = departmentRepository.findById(id).get();

            department.setName(departmentUpdate.getName());

            departmentRepository.save(department);
        } else {
            throw new RuntimeException("id ko ton tai");
        }
    }
}
