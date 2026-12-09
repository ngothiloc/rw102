package com.vti.spring_buoi1.repository;

import com.vti.spring_buoi1.entity.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPositionRepository extends JpaRepository<Position, Integer> {
}
