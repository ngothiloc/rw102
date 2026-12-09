package org.example.backend.service;

import org.example.entity.Account;
import org.example.entity.Student;

import java.util.Date;
import java.util.List;

public interface IStudentService {
    List<Student> findStudentAll();

    List<Student> findStudentByMajor(int id);

    boolean checkIdStudentExists(int id);

    boolean deleteStudentById(int id);

    boolean updateStudentMajor(int id, int idMajor);

    boolean createStudent(String fullName, String email, Date dateOfBirth, int majorId);
}
