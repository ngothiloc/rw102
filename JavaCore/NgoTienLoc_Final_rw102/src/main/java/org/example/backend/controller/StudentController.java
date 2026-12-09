package org.example.backend.controller;

import org.example.backend.service.IStudentService;
import org.example.backend.service.impl.MajorServiceImpl;
import org.example.backend.service.impl.StudentServiceImpl;
import org.example.entity.Account;
import org.example.entity.Student;

import java.util.Date;
import java.util.List;

public class StudentController {
    private IStudentService service;

    public StudentController() {
        this.service = new StudentServiceImpl();
    }

    public List<Student> findStudentAll() {
        return service.findStudentAll();
    }

    public List<Student> findStudentByMajor(int id) {
        return service.findStudentByMajor(id);
    }

    public boolean checkIdStudentExists(int id) {
        return service.checkIdStudentExists(id);
    }

    public boolean deleteStudentById(int id) {
        return service.deleteStudentById(id);
    }

    public boolean updateStudentMajor(int id, int idMajor) {
        return service.updateStudentMajor(id, idMajor);
    }

    public boolean createStudent(String fullName, String email, Date dateOfBirth, int majorId) {
        return service.createStudent(fullName, email, dateOfBirth, majorId);
    }
}
