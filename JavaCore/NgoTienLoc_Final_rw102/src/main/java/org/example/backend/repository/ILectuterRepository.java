package org.example.backend.repository;

import org.example.entity.Lecturer;

import java.util.List;

public interface ILectuterRepository {
    boolean checkIdIdTeacherExists(int id);

    List<Lecturer> findTeacherById(int id);
}
