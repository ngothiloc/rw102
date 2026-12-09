package org.example.backend.service;

import org.example.entity.Lecturer;

import java.util.List;

public interface ILectuterService {
    boolean checkIdIdTeacherExists(int id);

    List<Lecturer> findTeacherById(int id);
}
