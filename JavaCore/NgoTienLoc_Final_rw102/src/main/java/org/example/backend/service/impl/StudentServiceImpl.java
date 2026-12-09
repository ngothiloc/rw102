package org.example.backend.service.impl;

import org.example.backend.repository.IAccountRepository;
import org.example.backend.repository.IStudentRepository;
import org.example.backend.repository.impl.AccountRepositoryImpl;
import org.example.backend.repository.impl.StudentRepositoryImpl;
import org.example.backend.service.IStudentService;
import org.example.entity.Account;
import org.example.entity.Student;

import java.util.Date;
import java.util.List;

public class StudentServiceImpl implements IStudentService {
    private IStudentRepository studentRepository;

    public StudentServiceImpl(){
        this.studentRepository = new StudentRepositoryImpl();
    }
    @Override
    public List<Student> findStudentAll() {
        return studentRepository.findStudentAll();
    }

    @Override
    public List<Student> findStudentByMajor(int id) {
        return studentRepository.findStudentByMajor(id);
    }

    @Override
    public boolean checkIdStudentExists(int id) {
        return studentRepository.checkIdStudentExists(id);
    }

    @Override
    public boolean deleteStudentById(int id) {
        return studentRepository.deleteStudentById(id);
    }

    @Override
    public boolean updateStudentMajor(int id, int idMajor) {
        return studentRepository.updateStudentMajor(id, idMajor);
    }

    @Override
    public boolean createStudent(String fullName, String email, Date dateOfBirth, int majorId) {
        return studentRepository.createStudent(fullName, email, dateOfBirth, majorId);
    }
}
