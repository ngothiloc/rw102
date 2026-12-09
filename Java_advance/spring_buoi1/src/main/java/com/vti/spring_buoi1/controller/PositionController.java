package com.vti.spring_buoi1.controller;

import com.vti.spring_buoi1.entity.Position;
import com.vti.spring_buoi1.service.IPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")
public class PositionController {

    @Autowired
    private IPositionService positionService;

    @GetMapping("api/v1/positions")
    public List<Position> findAll() {
        return positionService.findAll();
    }
}
