package org.example.backend.controller;

import org.example.backend.service.IMajorService;
import org.example.backend.service.impl.LectuterServiceImpl;
import org.example.backend.service.impl.MajorServiceImpl;
import org.example.entity.Major;

import java.util.List;

public class MajorController {
    private IMajorService service;

    public MajorController() {
        this.service = new MajorServiceImpl();
    }

    public List<Major> findMajorAll() {
        return service.findMajorAll();
    }

    public boolean checkIdMajorExists(int id) {
        return service.checkIdMajorExists(id);
    }
}
