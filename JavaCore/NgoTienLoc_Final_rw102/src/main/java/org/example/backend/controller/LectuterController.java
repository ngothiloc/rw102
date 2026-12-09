package org.example.backend.controller;

import org.example.backend.service.ILectuterService;
import org.example.backend.service.impl.AccountServiceImpl;
import org.example.backend.service.impl.LectuterServiceImpl;
import org.example.entity.Lecturer;

import java.util.List;

public class LectuterController {
    private ILectuterService service;

    public LectuterController() {
        this.service = new LectuterServiceImpl();
    }

    public boolean checkIdIdTeacherExists(int id) {
        return service.checkIdIdTeacherExists(id);
    }

    public List<Lecturer> findTeacherById(int id) {
        return service.findTeacherById(id);
    }
}
