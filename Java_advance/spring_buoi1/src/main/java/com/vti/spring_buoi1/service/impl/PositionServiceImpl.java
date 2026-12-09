package com.vti.spring_buoi1.service.impl;

import com.vti.spring_buoi1.entity.Position;
import com.vti.spring_buoi1.repository.IPositionRepository;
import com.vti.spring_buoi1.service.IPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionServiceImpl implements IPositionService {

    @Autowired
    private IPositionRepository positionRepository;

    @Override
    public List<Position> findAll() {
        return positionRepository.findAll();
    }
}
