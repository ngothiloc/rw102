package org.example.backend.service.impl;

import org.example.backend.repository.IAccountRepository;
import org.example.backend.repository.ILectuterRepository;
import org.example.backend.repository.IMajorRepository;
import org.example.backend.repository.impl.AccountRepositoryImpl;
import org.example.backend.repository.impl.LectuterRepositoryImpl;
import org.example.backend.service.ILectuterService;
import org.example.entity.Lecturer;

import java.util.List;

public class LectuterServiceImpl implements ILectuterService {
    private ILectuterRepository lectuterRepository;

    public LectuterServiceImpl(){
        this.lectuterRepository = new LectuterRepositoryImpl();
    }
    @Override
    public boolean checkIdIdTeacherExists(int id) {
        return lectuterRepository.checkIdIdTeacherExists(id);
    }

    @Override
    public List<Lecturer> findTeacherById(int id) {
        return lectuterRepository.findTeacherById(id);
    }
}
