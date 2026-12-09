package org.example.backend.service.impl;

import org.example.backend.repository.IAccountRepository;
import org.example.backend.repository.IMajorRepository;
import org.example.backend.repository.impl.AccountRepositoryImpl;
import org.example.backend.repository.impl.MajorRepositoryImpl;
import org.example.backend.service.IMajorService;
import org.example.entity.Major;

import java.util.List;

public class MajorServiceImpl implements IMajorService {
    private IMajorRepository majorRepository;

    public MajorServiceImpl(){
        this.majorRepository = new MajorRepositoryImpl();
    }
    @Override
    public List<Major> findMajorAll() {
        return majorRepository.findMajorAll();
    }

    @Override
    public boolean checkIdMajorExists(int id) {
        return majorRepository.checkIdMajorExists(id);
    }
}
